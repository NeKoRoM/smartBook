package io.ktor.utils.p391io.core;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, m150671d2 = {"ktor-io"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class OutputLittleEndianKt {

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f170140a;

        static {
            int[] iArr = new int[ByteOrder.values().length];
            try {
                iArr[ByteOrder.f170108f.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f170140a = iArr;
        }
    }
}
