#version 330 core

#define PI 3.1415926535897932384626433832795

// Screen-space UV (0..1) provided by framebuffer.vert.
// This MUST be the same UV that esp_gradient.frag uses so that, at a given
// screen pixel, the sky tint resolves to the same gradient color as chams.
in vec2 v_TexturePosition;

uniform sampler2D u_Gradient;

layout (std140) uniform SkyUBO {
    // Packed like the RGB payload in esp_gradient.frag:
    //   .r = gradient row in the GradientRenderer atlas (from GradientStaticColor.red())
    //   .g = gradient angle (0..1)              (from GradientStaticColor.green())
    //   .b = unused here (saturation in ESP)    (GradientStaticColor.blue() == 1.0)
    //   .a = fill opacity
    vec4 u_Color;
};

out vec4 color;

void main() {
    // Math is duplicated from esp_gradient.frag / gui_gradient_filled.frag to
    // guarantee pixel-for-pixel equality with those shaders.
    float angle = (u_Color.g - 0.5) * 2.0 * PI;

    float cosG = cos(angle - PI);
    float sinG = sin(angle);

    float aCosG = acos(cosG);
    float aSinG = asin(sinG);

    float cG = (aCosG / PI) * 2 - 1;
    float sG = (aSinG / PI) * 2;

    float xB = step(0.25, u_Color.g) * step(u_Color.g, 0.75);
    float yB = step(0.5, u_Color.g);

    float xG = (xB - v_TexturePosition.x) * cG;
    float yG = (yB - v_TexturePosition.y) * sG;

    vec3 gradientColor = texture(u_Gradient, vec2((xG + yG), u_Color.r)).rgb;

    color = vec4(gradientColor, u_Color.a);
}
