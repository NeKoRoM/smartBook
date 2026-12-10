package com.google.firebase.tracing;

import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.ComponentRegistrarProcessor;
import com.google.firebase.tracing.ComponentMonitor;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes11.dex */
public class ComponentMonitor implements ComponentRegistrarProcessor {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Object m87054c(String str, Component component, ComponentContainer componentContainer) {
        try {
            FirebaseTrace.m87056b(str);
            return component.m82453h().create(componentContainer);
        } finally {
            FirebaseTrace.m87055a();
        }
    }

    @Override // com.google.firebase.components.ComponentRegistrarProcessor
    /* JADX INFO: renamed from: a */
    public List mo82488a(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (final Component componentM82460t : componentRegistrar.getComponents()) {
            final String strM82454i = componentM82460t.m82454i();
            if (strM82454i != null) {
                componentM82460t = componentM82460t.m82460t(new ComponentFactory() { // from class: z.a
                    @Override // com.google.firebase.components.ComponentFactory
                    public final Object create(ComponentContainer componentContainer) {
                        return ComponentMonitor.m87054c(strM82454i, componentM82460t, componentContainer);
                    }
                });
            }
            arrayList.add(componentM82460t);
        }
        return arrayList;
    }
}
