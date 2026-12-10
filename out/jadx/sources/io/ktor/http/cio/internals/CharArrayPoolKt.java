package io.ktor.http.cio.internals;

import com.json.mediationsdk.metadata.C13781a;
import io.ktor.utils.p391io.pool.DefaultPool;
import io.ktor.utils.p391io.pool.NoPoolImpl;
import io.ktor.utils.p391io.pool.ObjectPool;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0019\n\u0002\b\u0005\" \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0002\u0010\u0004¨\u0006\u0006"}, m150671d2 = {"Lio/ktor/utils/io/pool/ObjectPool;", "", "a", "Lio/ktor/utils/io/pool/ObjectPool;", "()Lio/ktor/utils/io/pool/ObjectPool;", "CharArrayPool", "ktor-http-cio"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class CharArrayPoolKt {

    /* JADX INFO: renamed from: a */
    private static final ObjectPool f168273a;

    static {
        f168273a = CharArrayPoolJvmKt.m147448a() ? new NoPoolImpl<char[]>() { // from class: io.ktor.http.cio.internals.CharArrayPoolKt$CharArrayPool$1
            @Override // io.ktor.utils.p391io.pool.ObjectPool
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public char[] mo147450E1() {
                return new char[C13781a.f101803n];
            }
        } : new DefaultPool<char[]>() { // from class: io.ktor.http.cio.internals.CharArrayPoolKt$CharArrayPool$2
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // io.ktor.utils.p391io.pool.DefaultPool
            /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
            public char[] mo146819e() {
                return new char[C13781a.f101803n];
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public static final ObjectPool m147449a() {
        return f168273a;
    }
}
