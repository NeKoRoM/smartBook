package p000a;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a.r1 */
/* JADX INFO: loaded from: classes11.dex */
public final class C0177r1 extends IllegalStateException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0177r1(String field) {
        super("Required field is null on response exception ".concat(field));
        Intrinsics.m151744j(field, "field");
    }
}
