package com.google.common.p200io;

import com.google.common.annotations.GwtIncompatible;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public abstract class ByteSink {

    /* JADX INFO: loaded from: classes3.dex */
    private final class AsCharSink extends CharSink {

        /* JADX INFO: renamed from: a */
        private final Charset f87802a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ByteSink f87803b;

        public String toString() {
            String string = this.f87803b.toString();
            String strValueOf = String.valueOf(this.f87802a);
            StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 13 + strValueOf.length());
            sb.append(string);
            sb.append(".asCharSink(");
            sb.append(strValueOf);
            sb.append(")");
            return sb.toString();
        }
    }
}
