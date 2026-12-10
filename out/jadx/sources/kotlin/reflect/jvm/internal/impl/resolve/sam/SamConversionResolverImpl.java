package kotlin.reflect.jvm.internal.impl.resolve.sam;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.storage.CacheWithNullableValues;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

/* JADX INFO: loaded from: classes4.dex */
public final class SamConversionResolverImpl implements SamConversionResolver {

    /* JADX INFO: renamed from: a */
    private final Iterable f179301a;

    /* JADX INFO: renamed from: b */
    private final CacheWithNullableValues f179302b;

    public SamConversionResolverImpl(StorageManager storageManager, Iterable samWithReceiverResolvers) {
        Intrinsics.m151744j(storageManager, "storageManager");
        Intrinsics.m151744j(samWithReceiverResolvers, "samWithReceiverResolvers");
        this.f179301a = samWithReceiverResolvers;
        this.f179302b = storageManager.mo157061h();
    }
}
