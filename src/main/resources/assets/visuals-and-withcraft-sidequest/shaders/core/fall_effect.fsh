#version 330

uniform vec4 ColorModulator;
uniform float progress;

in vec2 texCoord;
out vec4 fragColor;

void main() {
    vec4 color = vec4(0.0);

    float theta = atan(texCoord.x - 0.5, texCoord.y - 0.5);
    float rad = length(texCoord - 0.5);


    color.rgba +=  (1.0 - progress) * min(vec4(5.0), 0.3 / abs(sin((progress * -2.0) + rad * 4.0 * (0.4 + abs(sin(theta * 2.5))))));
    color.rgb *= vec3(1.0, 0.7, 0.4);


    color *= smoothstep(0.5, 0.4, rad);

    fragColor = color;
}
