#version 330
#extension GL_ARB_separate_shader_objects : require 


layout(std140) uniform LazuliCustomUniforms {
	float progress;
};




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
/*uniform float progress;*/

layout(location = 0) in vec2 texCoord;
layout(location = 0) out vec4 fragColor;

void main() {
    vec4 color = vec4(0.0);

    float theta = atan(texCoord.x - 0.5, texCoord.y - 0.5);
    float rad = length(texCoord - 0.5);


    color.rgba +=  (1.0 - progress) * min(vec4(5.0), 0.3 / abs(sin((progress * -2.0) + rad * 4.0 * (0.4 + abs(sin(theta * 2.5))))));
    color.rgb *= vec3(1.0, 0.7, 0.4);


    color *= smoothstep(0.5, 0.4, rad);

    fragColor = color;
}