package com.yandex.mobile.ads.impl;

import java.io.Closeable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.Buffer;
import okio.BufferedSource;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public abstract class mk1 implements Closeable {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.mk1$a */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class C22075a {
        private C22075a() {
        }

        public /* synthetic */ C22075a(int i3) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public static lk1 m138905a(byte[] bArr) {
            Intrinsics.m151744j(bArr, "<this>");
            Buffer bufferWrite = new Buffer().write(bArr);
            long length = bArr.length;
            Intrinsics.m151744j(bufferWrite, "<this>");
            return new lk1(length, null, bufferWrite);
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract long mo138615a();

    @Nullable
    /* JADX INFO: renamed from: b */
    public abstract ks0 mo138616b();

    @NotNull
    /* JADX INFO: renamed from: c */
    public abstract BufferedSource mo138617c();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        v12.m141843a((Closeable) mo138617c());
    }
}
