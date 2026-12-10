package com.yandex.metrica.identifiers.impl;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.IBinder;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.yandex.metrica.identifiers.impl.e */
/* JADX INFO: loaded from: classes9.dex */
public final class C19823e {

    /* JADX INFO: renamed from: a */
    private final ServiceConnectionC19822d f144754a;

    /* JADX INFO: renamed from: b */
    private final Function1 f144755b;

    /* JADX INFO: renamed from: c */
    private final String f144756c;

    /* JADX INFO: renamed from: d */
    private final C19841w f144757d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C19823e(Intent intent, Function1 converter, String serviceShortTag) {
        this(new ServiceConnectionC19822d(intent, serviceShortTag), converter, "[AdInServiceConnectionController-" + serviceShortTag + ']', serviceShortTag, new C19841w());
        Intrinsics.m151744j(intent, "intent");
        Intrinsics.m151744j(converter, "converter");
        Intrinsics.m151744j(serviceShortTag, "serviceShortTag");
    }

    public C19823e(ServiceConnectionC19822d connection, Function1 converter, String tag, String serviceShortTag, C19841w safePackageManager) {
        Intrinsics.m151744j(connection, "connection");
        Intrinsics.m151744j(converter, "converter");
        Intrinsics.m151744j(tag, "tag");
        Intrinsics.m151744j(serviceShortTag, "serviceShortTag");
        Intrinsics.m151744j(safePackageManager, "safePackageManager");
        this.f144754a = connection;
        this.f144755b = converter;
        this.f144756c = serviceShortTag;
        this.f144757d = safePackageManager;
    }

    /* JADX INFO: renamed from: a */
    public final Object m129996a(Context context) throws C19828j {
        ResolveInfo resolveInfoResolveService;
        Intrinsics.m151744j(context, "context");
        Intent intentM129992a = this.f144754a.m129992a();
        Intrinsics.m151743i(intentM129992a, "connection.intent");
        this.f144757d.getClass();
        IBinder iBinderM129993b = null;
        try {
            resolveInfoResolveService = context.getPackageManager().resolveService(intentM129992a, 0);
        } catch (Throwable unused) {
            resolveInfoResolveService = null;
        }
        if (resolveInfoResolveService == null) {
            throw new C19831m("could not resolve " + this.f144756c + " services");
        }
        try {
            if (this.f144754a.m129994c(context)) {
                iBinderM129993b = this.f144754a.m129993b(3000L);
            }
        } catch (Throwable unused2) {
        }
        if (iBinderM129993b != null) {
            return this.f144755b.invoke(iBinderM129993b);
        }
        throw new C19828j("could not bind to " + this.f144756c + " services");
    }

    /* JADX INFO: renamed from: b */
    public final void m129997b(Context context) {
        Intrinsics.m151744j(context, "context");
        try {
            this.f144754a.m129995d(context);
        } catch (Throwable unused) {
        }
    }
}
