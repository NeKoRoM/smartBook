package io.ktor.network.tls.extensions;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\"\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0006¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0002\u0010\u0004¨\u0006\u0006"}, m150671d2 = {"", "Lio/ktor/network/tls/extensions/NamedCurve;", "a", "Ljava/util/List;", "()Ljava/util/List;", "SupportedNamedCurves", "ktor-network-tls"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class NamedCurvesKt {

    /* JADX INFO: renamed from: a */
    private static final List f169020a = CollectionsKt.m151045q(NamedCurve.secp256r1, NamedCurve.secp384r1);

    /* JADX INFO: renamed from: a */
    public static final List m147992a() {
        return f169020a;
    }
}
