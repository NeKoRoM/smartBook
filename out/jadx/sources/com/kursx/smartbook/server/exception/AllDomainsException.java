package com.kursx.smartbook.server.exception;

import com.json.C13832nb;
import com.kursx.smartbook.p211db.model.Word;
import com.kursx.smartbook.server.exception.AllDomainsException;
import com.kursx.smartbook.shared.R;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.shared.extensions.ExceptionExtensionsKt;
import com.kursx.smartbook.shared.extensions.KotlinExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.SSLHandshakeException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\tJ\u000f\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\tJ\u000f\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\tJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\tJ\u000f\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\tJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\tJ\u000f\u0010\u0011\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\tJ\u000f\u0010\u0012\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\tJ\u000f\u0010\u0013\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\tJ\r\u0010\u0014\u001a\u00020\u0007¢\u0006\u0004\b\u0014\u0010\tJ\u0015\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m150671d2 = {"Lcom/kursx/smartbook/server/exception/AllDomainsException;", "Ljava/io/IOException;", "", "", "list", "<init>", "(Ljava/util/List;)V", "", "c", "()Z", "e", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "g", C13832nb.f102296q, "i", "m", "o", CampaignEx.JSON_KEY_AD_Q, CampaignEx.JSON_KEY_AD_K, "j", "f", "Lcom/kursx/smartbook/shared/StringResource;", "stringResource", "", TtmlNode.TAG_P, "(Lcom/kursx/smartbook/shared/StringResource;)Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "getList", "()Ljava/util/List;", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AllDomainsException extends IOException {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final List list;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AllDomainsException(List list) {
        super(CollectionsKt.m151091E0(list, Word.TAGS_SPLITTER, null, null, 0, null, new Function1() { // from class: s0.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AllDomainsException.m106264b((Throwable) obj);
            }
        }, 30, null) + " " + Locale.getDefault(), (Throwable) CollectionsKt.m151148u0(list));
        Intrinsics.m151744j(list, "list");
        this.list = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final CharSequence m106264b(Throwable e3) {
        Intrinsics.m151744j(e3, "e");
        return e3.getMessage() + "|" + ExceptionExtensionsKt.m108726a(e3);
    }

    /* JADX INFO: renamed from: c */
    private final boolean m106265c() {
        Object objU0 = CollectionsKt.m151148u0(this.list);
        IOException iOException = objU0 instanceof IOException ? (IOException) objU0 : null;
        if (iOException != null && IOExtensionsKt.m106281d(iOException)) {
            List<Throwable> list = this.list;
            if ((list instanceof Collection) && list.isEmpty()) {
                return true;
            }
            for (Throwable th : list) {
                IOException iOException2 = th instanceof IOException ? (IOException) th : null;
                if (iOException2 == null || (!IOExtensionsKt.m106281d(iOException2) && !IOExtensionsKt.m106295r(iOException2))) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    private final boolean m106266d() {
        Object objU0 = CollectionsKt.m151148u0(this.list);
        IOException iOException = objU0 instanceof IOException ? (IOException) objU0 : null;
        if (iOException != null && IOExtensionsKt.m106283f(iOException)) {
            List<Throwable> list = this.list;
            if ((list instanceof Collection) && list.isEmpty()) {
                return true;
            }
            for (Throwable th : list) {
                IOException iOException2 = th instanceof IOException ? (IOException) th : null;
                if (iOException2 == null || (!IOExtensionsKt.m106283f(iOException2) && !IOExtensionsKt.m106295r(iOException2))) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    private final boolean m106267e() {
        Object objU0 = CollectionsKt.m151148u0(this.list);
        IOException iOException = objU0 instanceof IOException ? (IOException) objU0 : null;
        if (iOException != null && IOExtensionsKt.m106284g(iOException)) {
            List<Throwable> list = this.list;
            if ((list instanceof Collection) && list.isEmpty()) {
                return true;
            }
            for (Throwable th : list) {
                IOException iOException2 = th instanceof IOException ? (IOException) th : null;
                if (iOException2 == null || (!IOExtensionsKt.m106284g(iOException2) && !IOExtensionsKt.m106295r(iOException2))) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    private final boolean m106268g() {
        Object objU0 = CollectionsKt.m151148u0(this.list);
        IOException iOException = objU0 instanceof IOException ? (IOException) objU0 : null;
        if (iOException != null && IOExtensionsKt.m106280c(iOException)) {
            List<Throwable> list = this.list;
            if ((list instanceof Collection) && list.isEmpty()) {
                return true;
            }
            for (Throwable th : list) {
                IOException iOException2 = th instanceof IOException ? (IOException) th : null;
                if (iOException2 == null || (!IOExtensionsKt.m106280c(iOException2) && !IOExtensionsKt.m106288k(iOException2) && !IOExtensionsKt.m106284g(iOException2))) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    private final boolean m106269i() {
        List<Throwable> list = this.list;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (Throwable th : list) {
            IOException iOException = th instanceof IOException ? (IOException) th : null;
            if (iOException != null && IOExtensionsKt.m106285h(iOException)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: j */
    private final boolean m106270j() {
        List<Throwable> list = this.list;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        for (Throwable th : list) {
            IOException iOException = th instanceof IOException ? (IOException) th : null;
            if (iOException == null || !IOExtensionsKt.m106286i(iOException)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: k */
    private final boolean m106271k() {
        List<Throwable> list = this.list;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        for (Throwable th : list) {
            IOException iOException = th instanceof IOException ? (IOException) th : null;
            if (iOException == null || !IOExtensionsKt.m106288k(iOException)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: m */
    private final boolean m106272m() {
        List list = this.list;
        boolean z2 = true;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (!(((Throwable) it.next()) instanceof SSLHandshakeException)) {
                    z2 = false;
                    break;
                }
            }
        }
        Boolean boolValueOf = Boolean.valueOf(z2);
        if (this.list.isEmpty()) {
            boolValueOf = null;
        }
        return KotlinExtensionsKt.m108754i(boolValueOf);
    }

    /* JADX INFO: renamed from: n */
    private final boolean m106273n() {
        Object objU0 = CollectionsKt.m151148u0(this.list);
        IOException iOException = objU0 instanceof IOException ? (IOException) objU0 : null;
        if (iOException != null && IOExtensionsKt.m106294q(iOException)) {
            List<Throwable> listM0 = CollectionsKt.m151132m0(this.list, 1);
            if ((listM0 instanceof Collection) && listM0.isEmpty()) {
                return true;
            }
            for (Throwable th : listM0) {
                IOException iOException2 = th instanceof IOException ? (IOException) th : null;
                if (iOException2 == null || (!IOExtensionsKt.m106294q(iOException2) && !IOExtensionsKt.m106284g(iOException2))) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: o */
    private final boolean m106274o() {
        List<Throwable> list = this.list;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        for (Throwable th : list) {
            IOException iOException = th instanceof IOException ? (IOException) th : null;
            if (iOException == null || !IOExtensionsKt.m106296s(iOException)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: q */
    private final boolean m106275q() {
        List<Throwable> list = this.list;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        for (Throwable th : list) {
            IOException iOException = th instanceof IOException ? (IOException) th : null;
            if (iOException == null || !IOExtensionsKt.m106299v(iOException)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m106276f() {
        return m106265c() || m106266d() || m106273n() || m106269i() || m106272m() || m106274o() || m106271k() || m106267e() || m106268g() || IOExtensionsKt.m106289l(this) || m106275q();
    }

    /* JADX INFO: renamed from: p */
    public final String m106277p(StringResource stringResource) {
        String strInvoke;
        Intrinsics.m151744j(stringResource, "stringResource");
        if (m106265c()) {
            strInvoke = "Software caused connection abort\n";
        } else if (m106273n()) {
            strInvoke = stringResource.invoke(R.string.f117795k7, new Object[0]);
        } else if (m106272m()) {
            strInvoke = "SSL Handshake Error\n";
        } else if (m106270j()) {
            strInvoke = "Network is unreachable\n";
        } else if (m106266d()) {
            strInvoke = "Connection refused\n";
        } else if (m106274o()) {
            strInvoke = "Connection error\n";
        } else if (m106267e()) {
            strInvoke = "Connection reset\n";
        } else if (m106275q()) {
            strInvoke = "Unexpected end of stream";
        } else if (m106269i()) {
            strInvoke = "";
        } else if (m106268g()) {
            strInvoke = "Failed to connect to servers\n";
        } else if (IOExtensionsKt.m106289l(this)) {
            strInvoke = "Network connection permission denied\n";
        } else {
            strInvoke = getLocalizedMessage() + "\n";
        }
        return strInvoke + stringResource.invoke(R.string.f117657W, new Object[0]);
    }
}
