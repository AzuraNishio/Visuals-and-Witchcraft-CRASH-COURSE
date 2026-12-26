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
uniform sampler2D Texture;

layout(location = 0) in vec2 texCoord0;
layout(location = 0) out vec4 fragColor;

void main() {
    vec4 color = texture(Texture, texCoord0) * ColorModulator;
    if (color.a == 0.0) {
        discard;
    }
    fragColor = color;
}