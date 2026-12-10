package kotlinx.coroutines.internal;

import java.util.List;
import kotlin.Metadata;
import kotlinx.coroutines.InternalCoroutinesApi;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: loaded from: classes8.dex */
@InternalCoroutinesApi
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m150671d2 = {"Lkotlinx/coroutines/internal/MissingMainCoroutineDispatcherFactory;", "Lkotlinx/coroutines/internal/MainDispatcherFactory;", "<init>", "()V", "", "allFactories", "Lkotlinx/coroutines/MainCoroutineDispatcher;", "c", "(Ljava/util/List;)Lkotlinx/coroutines/MainCoroutineDispatcher;", "", "a", "()I", "loadPriority", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class MissingMainCoroutineDispatcherFactory implements MainDispatcherFactory {

    /* JADX INFO: renamed from: a */
    public static final MissingMainCoroutineDispatcherFactory f182266a = new MissingMainCoroutineDispatcherFactory();

    private MissingMainCoroutineDispatcherFactory() {
    }

    @Override // kotlinx.coroutines.internal.MainDispatcherFactory
    /* JADX INFO: renamed from: a */
    public int mo158667a() {
        return -1;
    }

    @Override // kotlinx.coroutines.internal.MainDispatcherFactory
    /* JADX INFO: renamed from: b */
    public String mo158668b() {
        return MainDispatcherFactory.DefaultImpls.m159481a(this);
    }

    @Override // kotlinx.coroutines.internal.MainDispatcherFactory
    /* JADX INFO: renamed from: c */
    public MainCoroutineDispatcher mo158669c(List allFactories) {
        return new MissingMainCoroutineDispatcher(null, null, 2, null);
    }
}
