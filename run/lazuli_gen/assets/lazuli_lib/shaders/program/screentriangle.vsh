#version 330
#extension GL_ARB_separate_shader_objects : require 

//skipCompileCheck

layout(location = 0) out vec2 texCoord;

vec2 fullscreen_triangle_position() {
    return vec2((gl_VertexIndex << 1) & 2, gl_VertexIndex & 2) * 2.0 - 1.0;
}

void main() {
    vec2 position = fullscreen_triangle_position();

    #ifdef RENDERPEARL_DEPTH_IS_ZERO_TO_ONE
        float z = 0.0;
    #else
        float z = -1.0;
    #endif
    gl_Position = vec4(position, z, 1.0);
    texCoord = position * 0.5 + 0.5;
}