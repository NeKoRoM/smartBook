package com.google.firebase.components;

import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public interface ComponentRegistrarProcessor {

    /* JADX INFO: renamed from: a */
    public static final ComponentRegistrarProcessor f88940a = new ComponentRegistrarProcessor() { // from class: com.google.firebase.components.e
        @Override // com.google.firebase.components.ComponentRegistrarProcessor
        /* JADX INFO: renamed from: a */
        public final List mo82488a(ComponentRegistrar componentRegistrar) {
            return componentRegistrar.getComponents();
        }
    };

    /* JADX INFO: renamed from: a */
    List mo82488a(ComponentRegistrar componentRegistrar);
}
