#version 330 core

// Tried precompiling (using defined radius so loop unrolls) and minimal branching but it didn't seem to improve performance much.

in vec2 v_TexturePosition;
in vec2 v_TexelSize;

uniform sampler2D u_Texture;

layout (std140) uniform EspUBO {
    int fastRender;
    int inRadius;
    int outRadius;
    float glow;
    float outlineOpacity;
    float fillOpacity;
};

out vec4 color;

void main() {
    vec4 c = texture(u_Texture, v_TexturePosition);

    if (c.a != 0.0) {
        // Preserve original glyph color+alpha for outline before we touch fillOpacity.
        vec4 base = c;

        // --- Fill layer: glyph scaled by fillOpacity ---
        vec4 fillColor = c;
        fillColor.a *= fillOpacity;

        // --- Outline layer (computed from *base*, i.e., pre-fillOpacity glyph) ---
        vec4 outlineColor = vec4(0.0);
        if (inRadius > 0) {
            float bestDist2 = float(inRadius * inRadius + 1.0);
            int r = inRadius;

            // Simple fastRender-style coarse check: look for any transparent sample near the edge
            if (fastRender > 0 && r > 3) {
                int step = max(r / max(fastRender, 1), 1);

                bool present = false;
                for (int x = -r; x <= r; ) {
                    for (int y = -r; y <= r; ) {
                        vec4 sEdge = texture(u_Texture, v_TexturePosition + v_TexelSize * vec2(x, y));
                        if (sEdge.a == 0.0) { present = true; break; }
                        // advance y ensuring we hit r exactly even if step doesn't divide
                        int nextY = y + step;
                        y = (nextY > r && y != r) ? r : nextY;
                    }
                    if (present) break;
                    // advance x ensuring we hit r exactly even if step doesn't divide
                    int nextX = x + step;
                    x = (nextX > r && x != r) ? r : nextX;
                }
                if (!present) {
                    c = fillColor;
                    color = c;
                    return;
                }
            }

            // Full square scan to find nearest transparent pixel (distance inward)
            for (int x = -r; x <= r; ++x) {
                for (int y = -r; y <= r; ++y) {
                    vec4 sEdge = texture(u_Texture, v_TexturePosition + v_TexelSize * vec2(x, y));
                    if (sEdge.a == 0.0) {
                        float d2 = float(x * x + y * y);
                        if (d2 < bestDist2) bestDist2 = d2;
                    }
                }
            }

            float limit = float(r * r);
            if (bestDist2 <= limit) {
                float d = clamp(bestDist2 / limit, 0.0, 1.0);
                float oAlpha = base.a * outlineOpacity * (1.0 - pow(d, glow));
                outlineColor = vec4(base.rgb, oAlpha);
            }

            // Composite outline over fill
            float outAlpha = outlineColor.a + fillColor.a * (1.0 - outlineColor.a);
            vec3  outRGB   = (outlineColor.rgb * outlineColor.a +
            fillColor.rgb   * fillColor.a * (1.0 - outlineColor.a)) / max(outAlpha, 1e-6);
            c = vec4(outRGB, outAlpha);
        } else {
            c = fillColor; // No outline, just use the fill color.
        }
    } else {
        float bestDist2 = float(outRadius * outRadius + 1);
        vec4 bestC = vec4(0.0);

        // Simple fastRender-style coarse check: sample a grid with step = outRadius/fastRender
        if (fastRender > 0 && outRadius > 3) {
            int step = max(outRadius / max(fastRender, 1), 1);
            bool present = false;
            for (int x = -outRadius; x <= outRadius; ) {
                for (int y = -outRadius; y <= outRadius; ) {
                    vec4 sEdge = texture(u_Texture, v_TexturePosition + v_TexelSize * vec2(x, y));
                    if (sEdge.a > 0.0) { present = true; break; }
                    int nextY = y + step;
                    y = (nextY > outRadius && y != outRadius) ? outRadius : nextY;
                }
                if (present) break;
                int nextX = x + step;
                x = (nextX > outRadius && x != outRadius) ? outRadius : nextX;
            }
            if (!present) {
                discard;
            }
        }

        // Full square scan to find nearest non-transparent pixel (distance outward)
        for (int x = -outRadius; x <= outRadius; ++x) {
            for (int y = -outRadius; y <= outRadius; ++y) {
                vec4 sEdge = texture(u_Texture, v_TexturePosition + v_TexelSize * vec2(x, y));
                if (sEdge.a > 0.0) {
                    float d2 = float(x * x + y * y);
                    if (d2 < bestDist2) { bestDist2 = d2; bestC = sEdge; }
                }
            }
        }

        float limit = float(outRadius * outRadius);
        float d = clamp(bestDist2 / limit, 0.0, 1.0);
        c = bestC;
        c.a = outlineOpacity * (1.0 - pow(d, glow)) * c.a;
    }

    color = c;
}
