package com.example.overlay.module.impl;

import com.example.overlay.module.Module;

public class EspModule extends Module {
    private final TargetEditorModule targetEditor;
    public boolean tracers = false;
    public boolean boxes = true;

    public EspModule(TargetEditorModule targetEditor) {
        super("ESP", false);
        this.targetEditor = targetEditor;
    }

    public TargetEditorModule getTargetEditor() {
        return targetEditor;
    }
}
