package io.ktor.http.cio;

import androidx.compose.animation.AbstractC0536a;
import com.google.android.gms.drive.MetadataChangeSet;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.ktor.http.cio.internals.AsciiCharTree;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u000f\u0018\u0000 \u00162\u00020\u0001:\u0001\u001fB5\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, m150671d2 = {"Lio/ktor/http/cio/ConnectionOptions;", "", "", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "keepAlive", "upgrade", "", "", "extraOptions", "<init>", "(ZZZLjava/util/List;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/lang/String;", "toString", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Z", "e", "()Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "f", "c", "g", "Ljava/util/List;", "getExtraOptions", "()Ljava/util/List;", "Companion", "ktor-http-cio"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ConnectionOptions {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f */
    private static final ConnectionOptions f168136f;

    /* JADX INFO: renamed from: g */
    private static final ConnectionOptions f168137g;

    /* JADX INFO: renamed from: h */
    private static final ConnectionOptions f168138h;

    /* JADX INFO: renamed from: i */
    private static final AsciiCharTree f168139i;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final boolean close;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final boolean keepAlive;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final boolean upgrade;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final List extraOptions;

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\bR\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u000e\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000f\u0010\rR&\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00060\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m150671d2 = {"Lio/ktor/http/cio/ConnectionOptions$Companion;", "", "<init>", "()V", "", "connection", "Lio/ktor/http/cio/ConnectionOptions;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/CharSequence;)Lio/ktor/http/cio/ConnectionOptions;", "c", "Close", "Lio/ktor/http/cio/ConnectionOptions;", "a", "()Lio/ktor/http/cio/ConnectionOptions;", "KeepAlive", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lio/ktor/http/cio/internals/AsciiCharTree;", "Lkotlin/Pair;", "", "knownTypes", "Lio/ktor/http/cio/internals/AsciiCharTree;", "ktor-http-cio"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: d */
        private final ConnectionOptions m147334d(CharSequence connection) {
            int i3;
            int i4;
            int length = connection.length();
            ConnectionOptions connectionOptionsM147336b = null;
            ArrayList arrayList = null;
            int i5 = 0;
            int i6 = 0;
            while (i5 < length) {
                while (true) {
                    char cCharAt = connection.charAt(i5);
                    if (cCharAt != ' ' && cCharAt != ',') {
                        i3 = i5;
                        i4 = i3;
                        break;
                    }
                    i5++;
                    if (i5 >= length) {
                        i3 = i5;
                        i4 = i6;
                        break;
                    }
                }
                while (i3 < length) {
                    char cCharAt2 = connection.charAt(i3);
                    if (cCharAt2 == ' ' || cCharAt2 == ',') {
                        break;
                    }
                    i3++;
                }
                Pair pair = (Pair) CollectionsKt.m151113a1(ConnectionOptions.f168139i.m147422a(connection, i4, i3, true, new Function2<Character, Integer, Boolean>() { // from class: io.ktor.http.cio.ConnectionOptions$Companion$parseSlow$detected$1
                    /* JADX INFO: renamed from: b */
                    public final Boolean m147341b(char c3, int i7) {
                        return Boolean.FALSE;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        return m147341b(((Character) obj).charValue(), ((Number) obj2).intValue());
                    }
                }));
                if (pair == null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(connection.subSequence(i4, i3).toString());
                } else if (connectionOptionsM147336b == null) {
                    connectionOptionsM147336b = (ConnectionOptions) pair.m150682f();
                } else {
                    boolean z2 = true;
                    boolean z3 = connectionOptionsM147336b.getClose() || ((ConnectionOptions) pair.m150682f()).getClose();
                    boolean z4 = connectionOptionsM147336b.getKeepAlive() || ((ConnectionOptions) pair.m150682f()).getKeepAlive();
                    if (!connectionOptionsM147336b.getUpgrade() && !((ConnectionOptions) pair.m150682f()).getUpgrade()) {
                        z2 = false;
                    }
                    connectionOptionsM147336b = new ConnectionOptions(z3, z4, z2, CollectionsKt.m151042n());
                }
                i5 = i3;
                i6 = i4;
            }
            if (connectionOptionsM147336b == null) {
                connectionOptionsM147336b = m147336b();
            }
            return arrayList == null ? connectionOptionsM147336b : new ConnectionOptions(connectionOptionsM147336b.getClose(), connectionOptionsM147336b.getKeepAlive(), connectionOptionsM147336b.getUpgrade(), arrayList);
        }

        /* JADX INFO: renamed from: a */
        public final ConnectionOptions m147335a() {
            return ConnectionOptions.f168136f;
        }

        /* JADX INFO: renamed from: b */
        public final ConnectionOptions m147336b() {
            return ConnectionOptions.f168137g;
        }

        /* JADX INFO: renamed from: c */
        public final ConnectionOptions m147337c(CharSequence connection) {
            if (connection == null) {
                return null;
            }
            List listM147421b = AsciiCharTree.m147421b(ConnectionOptions.f168139i, connection, 0, 0, true, new Function2<Character, Integer, Boolean>() { // from class: io.ktor.http.cio.ConnectionOptions$Companion$parse$known$1
                /* JADX INFO: renamed from: b */
                public final Boolean m147340b(char c3, int i3) {
                    return Boolean.FALSE;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return m147340b(((Character) obj).charValue(), ((Number) obj2).intValue());
                }
            }, 6, null);
            return listM147421b.size() == 1 ? (ConnectionOptions) ((Pair) listM147421b.get(0)).m150682f() : m147334d(connection);
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        boolean z2 = false;
        List list = null;
        ConnectionOptions connectionOptions = new ConnectionOptions(true, z2, false, list, 14, defaultConstructorMarker);
        f168136f = connectionOptions;
        ConnectionOptions connectionOptions2 = new ConnectionOptions(false, true, false, null, 13, null);
        f168137g = connectionOptions2;
        ConnectionOptions connectionOptions3 = new ConnectionOptions(false, z2, true, list, 11, defaultConstructorMarker);
        f168138h = connectionOptions3;
        f168139i = AsciiCharTree.INSTANCE.m147425b(CollectionsKt.m151045q(TuplesKt.m150704a(CampaignEx.JSON_NATIVE_VIDEO_CLOSE, connectionOptions), TuplesKt.m150704a("keep-alive", connectionOptions2), TuplesKt.m150704a("upgrade", connectionOptions3)), new Function1<Pair<? extends String, ? extends ConnectionOptions>, Integer>() { // from class: io.ktor.http.cio.ConnectionOptions$Companion$knownTypes$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Integer invoke(Pair it) {
                Intrinsics.m151744j(it, "it");
                return Integer.valueOf(((String) it.m150681e()).length());
            }
        }, new Function2<Pair<? extends String, ? extends ConnectionOptions>, Integer, Character>() { // from class: io.ktor.http.cio.ConnectionOptions$Companion$knownTypes$2
            /* JADX INFO: renamed from: b */
            public final Character m147339b(Pair t2, int i3) {
                Intrinsics.m151744j(t2, "t");
                return Character.valueOf(((String) t2.m150681e()).charAt(i3));
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return m147339b((Pair) obj, ((Number) obj2).intValue());
            }
        });
    }

    public ConnectionOptions(boolean z2, boolean z3, boolean z4, List extraOptions) {
        Intrinsics.m151744j(extraOptions, "extraOptions");
        this.close = z2;
        this.keepAlive = z3;
        this.upgrade = z4;
        this.extraOptions = extraOptions;
    }

    public /* synthetic */ ConnectionOptions(boolean z2, boolean z3, boolean z4, List list, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? false : z2, (i3 & 2) != 0 ? false : z3, (i3 & 4) != 0 ? false : z4, (i3 & 8) != 0 ? CollectionsKt.m151042n() : list);
    }

    /* JADX INFO: renamed from: d */
    private final String m147330d() throws IOException {
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList(this.extraOptions.size() + 3);
        if (this.close) {
            arrayList.add(CampaignEx.JSON_NATIVE_VIDEO_CLOSE);
        }
        if (this.keepAlive) {
            arrayList.add("keep-alive");
        }
        if (this.upgrade) {
            arrayList.add("Upgrade");
        }
        if (!this.extraOptions.isEmpty()) {
            arrayList.addAll(this.extraOptions);
        }
        CollectionsKt___CollectionsKt.m151088B0(arrayList, sb, (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 2) != 0 ? ", " : null, (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 4) != 0 ? "" : null, (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 8) == 0 ? null : "", (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 16) != 0 ? -1 : 0, (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 32) != 0 ? "..." : null, (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 64) != 0 ? null : null);
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getClose() {
        return this.close;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !Intrinsics.m151739e(Reflection.m151767b(ConnectionOptions.class), Reflection.m151767b(other.getClass()))) {
            return false;
        }
        ConnectionOptions connectionOptions = (ConnectionOptions) other;
        return this.close == connectionOptions.close && this.keepAlive == connectionOptions.keepAlive && this.upgrade == connectionOptions.upgrade && Intrinsics.m151739e(this.extraOptions, connectionOptions.extraOptions);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getKeepAlive() {
        return this.keepAlive;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getUpgrade() {
        return this.upgrade;
    }

    public int hashCode() {
        return (((((AbstractC0536a.m3176a(this.close) * 31) + AbstractC0536a.m3176a(this.keepAlive)) * 31) + AbstractC0536a.m3176a(this.upgrade)) * 31) + this.extraOptions.hashCode();
    }

    public String toString() {
        if (!this.extraOptions.isEmpty()) {
            return m147330d();
        }
        boolean z2 = this.close;
        if (z2 && !this.keepAlive && !this.upgrade) {
            return CampaignEx.JSON_NATIVE_VIDEO_CLOSE;
        }
        if (z2 || !this.keepAlive || this.upgrade) {
            return (!z2 && this.keepAlive && this.upgrade) ? "keep-alive, Upgrade" : m147330d();
        }
        return "keep-alive";
    }
}
