#version 330 core

in vec2 v_TexturePosition;
in vec2 v_TexelSize;

uniform sampler2D u_Texture;
uniform sampler2D u_Image;

layout (std140) uniform EspImageUBO {
    float imageOpacity;
};

out vec4 color;

void main() {
    float mask = texture(u_Texture, v_TexturePosition).a;
    if (mask <= 0.0) discard;

    vec4 img = texture(u_Image, v_TexturePosition);
    color = vec4(img.rgb, imageOpacity * mask);
}
