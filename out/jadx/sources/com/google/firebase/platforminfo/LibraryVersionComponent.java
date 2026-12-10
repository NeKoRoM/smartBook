package com.google.firebase.platforminfo;

import android.content.Context;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.components.Dependency;

/* JADX INFO: loaded from: classes12.dex */
public class LibraryVersionComponent {

    /* JADX INFO: loaded from: classes2.dex */
    public interface VersionExtractor<T> {
        /* JADX INFO: renamed from: a */
        String mo82440a(Object obj);
    }

    /* JADX INFO: renamed from: b */
    public static Component m86378b(String str, String str2) {
        return Component.m82447l(LibraryVersion.m86376a(str, str2), LibraryVersion.class);
    }

    /* JADX INFO: renamed from: c */
    public static Component m86379c(final String str, final VersionExtractor versionExtractor) {
        return Component.m82448m(LibraryVersion.class).m82465b(Dependency.m82528l(Context.class)).m82469f(new ComponentFactory() { // from class: com.google.firebase.platforminfo.b
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return LibraryVersionComponent.m86380d(str, versionExtractor, componentContainer);
            }
        }).m82467d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static /* synthetic */ LibraryVersion m86380d(String str, VersionExtractor versionExtractor, ComponentContainer componentContainer) {
        return LibraryVersion.m86376a(str, versionExtractor.mo82440a((Context) componentContainer.mo82471a(Context.class)));
    }
}
