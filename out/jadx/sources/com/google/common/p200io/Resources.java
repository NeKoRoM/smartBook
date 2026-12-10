package com.google.common.p200io;

import com.google.common.annotations.GwtIncompatible;
import java.io.InputStream;
import java.net.URL;
import java.util.List;

/* JADX INFO: loaded from: classes11.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public final class Resources {

    /* JADX INFO: renamed from: com.google.common.io.Resources$1 */
    /* JADX INFO: loaded from: classes10.dex */
    class C113611 implements LineProcessor<List<String>> {
    }

    /* JADX INFO: loaded from: classes10.dex */
    private static final class UrlByteSource extends ByteSource {

        /* JADX INFO: renamed from: a */
        private final URL f87871a;

        @Override // com.google.common.p200io.ByteSource
        /* JADX INFO: renamed from: a */
        public InputStream mo81520a() {
            return this.f87871a.openStream();
        }

        public String toString() {
            String strValueOf = String.valueOf(this.f87871a);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 24);
            sb.append("Resources.asByteSource(");
            sb.append(strValueOf);
            sb.append(")");
            return sb.toString();
        }
    }
}
