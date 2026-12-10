package io.ktor.utils.p391io.core;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\n\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lio/ktor/utils/io/core/Input;", "", "a", "(Lio/ktor/utils/io/core/Input;)S", "ktor-io"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class InputLittleEndianKt {

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f170131a;

        static {
            int[] iArr = new int[ByteOrder.values().length];
            try {
                iArr[ByteOrder.f170108f.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f170131a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final short m148903a(Input input) {
        Intrinsics.m151744j(input, "<this>");
        return Short.reverseBytes(InputPrimitivesKt.m148912i(input));
    }
}
