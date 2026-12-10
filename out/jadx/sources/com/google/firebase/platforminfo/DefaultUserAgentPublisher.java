package com.google.firebase.platforminfo;

import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.components.Dependency;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class DefaultUserAgentPublisher implements UserAgentPublisher {

    /* JADX INFO: renamed from: a */
    private final String f91832a;

    /* JADX INFO: renamed from: b */
    private final GlobalLibraryVersionRegistrar f91833b;

    DefaultUserAgentPublisher(Set set, GlobalLibraryVersionRegistrar globalLibraryVersionRegistrar) {
        this.f91832a = m86372d(set);
        this.f91833b = globalLibraryVersionRegistrar;
    }

    /* JADX INFO: renamed from: b */
    public static Component m86370b() {
        return Component.m82445e(UserAgentPublisher.class).m82465b(Dependency.m82531o(LibraryVersion.class)).m82469f(new ComponentFactory() { // from class: com.google.firebase.platforminfo.a
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return DefaultUserAgentPublisher.m86371c(componentContainer);
            }
        }).m82467d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static /* synthetic */ UserAgentPublisher m86371c(ComponentContainer componentContainer) {
        return new DefaultUserAgentPublisher(componentContainer.mo82472b(LibraryVersion.class), GlobalLibraryVersionRegistrar.m86373a());
    }

    /* JADX INFO: renamed from: d */
    private static String m86372d(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            LibraryVersion libraryVersion = (LibraryVersion) it.next();
            sb.append(libraryVersion.mo86367b());
            sb.append('/');
            sb.append(libraryVersion.mo86368c());
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    @Override // com.google.firebase.platforminfo.UserAgentPublisher
    public String getUserAgent() {
        if (this.f91833b.m86374b().isEmpty()) {
            return this.f91832a;
        }
        return this.f91832a + ' ' + m86372d(this.f91833b.m86374b());
    }
}
