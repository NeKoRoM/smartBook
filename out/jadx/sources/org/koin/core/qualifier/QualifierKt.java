package org.koin.core.qualifier;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004*\n\u0010\u0005\"\u00020\u00002\u00020\u0000¨\u0006\u0006"}, m150671d2 = {"", "name", "Lorg/koin/core/qualifier/StringQualifier;", "a", "(Ljava/lang/String;)Lorg/koin/core/qualifier/StringQualifier;", "QualifierValue", "koin-core"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class QualifierKt {
    /* JADX INFO: renamed from: a */
    public static final StringQualifier m165157a(String name) {
        Intrinsics.m151744j(name, "name");
        return new StringQualifier(name);
    }
}
