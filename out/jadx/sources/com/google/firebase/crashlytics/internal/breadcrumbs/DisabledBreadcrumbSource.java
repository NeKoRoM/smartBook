package com.google.firebase.crashlytics.internal.breadcrumbs;

import com.google.firebase.crashlytics.internal.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class DisabledBreadcrumbSource implements BreadcrumbSource {
    @Override // com.google.firebase.crashlytics.internal.breadcrumbs.BreadcrumbSource
    /* JADX INFO: renamed from: a */
    public void mo82674a(BreadcrumbHandler breadcrumbHandler) {
        Logger.m82701f().m82702b("Could not register handler for breadcrumbs events.");
    }
}
