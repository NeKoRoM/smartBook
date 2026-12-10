package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.l4 */
/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension
public final class C21969l4 {

    /* JADX INFO: renamed from: c */
    @NotNull
    private static final Object f154873c = new Object();

    /* JADX INFO: renamed from: d */
    @Nullable
    private static volatile C21969l4 f154874d;

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f154875e = 0;

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ArrayList f154876a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ArrayList f154877b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.l4$a */
    @SourceDebugExtension
    public static final class a {
        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public static C21969l4 m138378a() {
            C21969l4 c21969l4;
            C21969l4 c21969l5 = C21969l4.f154874d;
            if (c21969l5 != null) {
                return c21969l5;
            }
            synchronized (C21969l4.f154873c) {
                c21969l4 = C21969l4.f154874d;
                if (c21969l4 == null) {
                    c21969l4 = new C21969l4(0);
                    C21969l4.f154874d = c21969l4;
                }
            }
            return c21969l4;
        }
    }

    private C21969l4() {
        this.f154876a = new ArrayList();
        this.f154877b = new ArrayList();
    }

    public /* synthetic */ C21969l4(int i3) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public final void m138374a(@NotNull String id) {
        Intrinsics.m151744j(id, "id");
        synchronized (f154873c) {
            this.f154877b.remove(id);
            this.f154877b.add(id);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m138375b(@NotNull String id) {
        Intrinsics.m151744j(id, "id");
        synchronized (f154873c) {
            this.f154876a.remove(id);
            this.f154876a.add(id);
        }
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final List<String> m138376c() {
        List<String> listO1;
        synchronized (f154873c) {
            listO1 = CollectionsKt.m151137o1(this.f154877b);
        }
        return listO1;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final List<String> m138377d() {
        List<String> listO1;
        synchronized (f154873c) {
            listO1 = CollectionsKt.m151137o1(this.f154876a);
        }
        return listO1;
    }
}
