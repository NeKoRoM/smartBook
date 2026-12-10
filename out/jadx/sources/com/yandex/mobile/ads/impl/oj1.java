package com.yandex.mobile.ads.impl;

import java.io.IOException;
import kotlin.Deprecated;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import okio.BufferedSink;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public abstract class oj1 {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.oj1$a */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class C22193a {
        private C22193a() {
        }

        public /* synthetic */ C22193a(int i3) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public static nj1 m139487a(byte[] bArr) {
            int length = bArr.length;
            Intrinsics.m151744j(bArr, "<this>");
            long length2 = bArr.length;
            long j3 = 0;
            long j4 = length;
            byte[] bArr2 = v12.f159682a;
            if ((j3 | j4) < 0 || j3 > length2 || length2 - j3 < j4) {
                throw new ArrayIndexOutOfBoundsException();
            }
            return new nj1(null, bArr, length, 0);
        }
    }

    @JvmStatic
    @NotNull
    @Deprecated
    @JvmOverloads
    /* JADX INFO: renamed from: a */
    public static final nj1 m139486a(@NotNull byte[] content) {
        Intrinsics.m151744j(content, "content");
        int length = content.length;
        Intrinsics.m151744j(content, "content");
        Intrinsics.m151744j(content, "<this>");
        long length2 = content.length;
        long j3 = 0;
        long j4 = length;
        byte[] bArr = v12.f159682a;
        if ((j3 | j4) < 0 || j3 > length2 || length2 - j3 < j4) {
            throw new ArrayIndexOutOfBoundsException();
        }
        return new nj1(null, content, length, 0);
    }

    /* JADX INFO: renamed from: a */
    public abstract long mo139170a() throws IOException;

    /* JADX INFO: renamed from: a */
    public abstract void mo139171a(@NotNull BufferedSink bufferedSink) throws IOException;

    @Nullable
    /* JADX INFO: renamed from: b */
    public abstract ks0 mo139172b();
}
