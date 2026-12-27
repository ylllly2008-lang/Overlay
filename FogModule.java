package com.example.overlay.module.impl;

import com.example.overlay.module.Module;

public class FogModule extends Module {
    public float startDistance = 16.0f;
    public float endDistance = 96.0f;
    public int colorRgb = 0x2B3A4A;

    public FogModule() {
        super("Fog", false);
    }
}
