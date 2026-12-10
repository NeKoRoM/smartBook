package io.ktor.http;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"", "size", "Lio/ktor/http/ParametersBuilder;", "a", "(I)Lio/ktor/http/ParametersBuilder;", "ktor-http"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ParametersKt {
    /* JADX INFO: renamed from: a */
    public static final ParametersBuilder m147165a(int i3) {
        return new ParametersBuilderImpl(i3);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ ParametersBuilder m147166b(int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i3 = 8;
        }
        return m147165a(i3);
    }
}
