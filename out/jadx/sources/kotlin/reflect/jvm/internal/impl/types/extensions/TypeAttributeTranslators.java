package kotlin.reflect.jvm.internal.impl.types.extensions;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes11.dex */
@SourceDebugExtension
public final class TypeAttributeTranslators {

    /* JADX INFO: renamed from: a */
    private final List f180085a;

    public TypeAttributeTranslators(List translators) {
        Intrinsics.m151744j(translators, "translators");
        this.f180085a = translators;
    }

    /* JADX INFO: renamed from: a */
    public final List m157591a() {
        return this.f180085a;
    }
}
