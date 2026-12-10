package com.kursx.fb2;

import android.util.Base64;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/kursx/fb2/Binary;", "", "a", "(Lcom/kursx/fb2/Binary;)[B", "fb2_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ExtensionsKt {
    /* JADX INFO: renamed from: a */
    public static final byte[] m99287a(Binary binary) {
        if (binary == null) {
            return null;
        }
        try {
            return Base64.decode(binary.f104968c, 0);
        } catch (IllegalArgumentException e3) {
            e3.printStackTrace();
            return null;
        } catch (OutOfMemoryError e4) {
            e4.printStackTrace();
            return null;
        }
    }
}
