#version 330
#extension GL_ARB_separate_shader_objects : require 


layout(std140) uniform Projection {
    mat4 ProjMat;
};




layout(std140) uniform DynamicTransforms {
    mat4 ModelViewMat;
    mat4 TextureMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
};



/*uniform vec4 ColorModulator;*/

layout(location = 0) in vec2 texCoord0;
layout(location = 0) out vec4 fragColor;

void main() {
    vec4 color = vec4(1.0);

    color.a = smoothstep(0.95, 0.954, fract(max(2.0 * abs(texCoord0.x - 0.5), 2.0 * abs(texCoord0.y - 0.5))));
    color.a += smoothstep(0.975, 0.977, 1.0 - abs(abs(texCoord0.x - texCoord0.y))) * 0.5;
    color.a += smoothstep(0.975, 0.977, 1.0 - abs(abs((1.0 - texCoord0.x) - texCoord0.y))) * 0.5;
    color.a += 0.1;
    if (color.a == 0.0) {
        discard;
    }

    fragColor = color * ColorModulator;
}