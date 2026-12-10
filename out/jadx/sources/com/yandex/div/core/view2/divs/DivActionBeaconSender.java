package com.yandex.div.core.view2.divs;

import android.net.Uri;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.services.core.network.model.HttpRequest;
import com.yandex.android.beacon.SendBeaconManager;
import com.yandex.div.core.dagger.DivScope;
import com.yandex.div.internal.Assert;
import com.yandex.div.internal.KAssert;
import com.yandex.div.json.expressions.Expression;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.DivAction;
import com.yandex.div2.DivSightAction;
import com.yandex.yatagan.Lazy;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\b\u0011\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001fB-\b\u0007\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r*\u00020\n2\u0006\u0010\f\u001a\u00020\u000bH\u0012¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r*\u00020\u00112\u0006\u0010\f\u001a\u00020\u000bH\u0012¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\u0005*\u0004\u0018\u00010\u000eH\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001c\u0010\u0019R\u001c\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001dR\u0014\u0010\u0006\u001a\u00020\u00058\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00058\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001e¨\u0006 "}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/DivActionBeaconSender;", "", "Lcom/yandex/yatagan/Lazy;", "Lcom/yandex/android/beacon/SendBeaconManager;", "sendBeaconManagerLazy", "", "isTapBeaconsEnabled", "isVisibilityBeaconsEnabled", "<init>", "(Lcom/yandex/yatagan/Lazy;ZZ)V", "Lcom/yandex/div2/DivAction;", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "", "", "e", "(Lcom/yandex/div2/DivAction;Lcom/yandex/div/json/expressions/ExpressionResolver;)Ljava/util/Map;", "Lcom/yandex/div2/DivSightAction;", "f", "(Lcom/yandex/div2/DivSightAction;Lcom/yandex/div/json/expressions/ExpressionResolver;)Ljava/util/Map;", "a", "(Ljava/lang/String;)Z", "action", "", "c", "(Lcom/yandex/div2/DivAction;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/yandex/div2/DivSightAction;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/yatagan/Lazy;", "Z", "Companion", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@DivScope
@SourceDebugExtension
public class DivActionBeaconSender {

    /* JADX INFO: renamed from: d */
    private static final Companion f132835d = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Lazy sendBeaconManagerLazy;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final boolean isTapBeaconsEnabled;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final boolean isVisibilityBeaconsEnabled;

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/DivActionBeaconSender$Companion;", "", "()V", "HTTPS_SCHEME", "", "HTTP_HEADER_REFERER", "HTTP_SCHEME", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    private static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public DivActionBeaconSender(Lazy sendBeaconManagerLazy, boolean z2, boolean z3) {
        Intrinsics.m151744j(sendBeaconManagerLazy, "sendBeaconManagerLazy");
        this.sendBeaconManagerLazy = sendBeaconManagerLazy;
        this.isTapBeaconsEnabled = z2;
        this.isVisibilityBeaconsEnabled = z3;
    }

    /* JADX INFO: renamed from: a */
    private boolean m121407a(String str) {
        return (Intrinsics.m151739e(str, "http") || Intrinsics.m151739e(str, HttpRequest.DEFAULT_SCHEME)) ? false : true;
    }

    /* JADX INFO: renamed from: e */
    private Map m121408e(DivAction divAction, ExpressionResolver expressionResolver) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Expression expression = divAction.referer;
        if (expression != null) {
            String string = ((Uri) expression.mo124184c(expressionResolver)).toString();
            Intrinsics.m151743i(string, "referer.evaluate(resolver).toString()");
            linkedHashMap.put("Referer", string);
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: f */
    private Map m121409f(DivSightAction divSightAction, ExpressionResolver expressionResolver) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Expression referer = divSightAction.getReferer();
        if (referer != null) {
            String string = ((Uri) referer.mo124184c(expressionResolver)).toString();
            Intrinsics.m151743i(string, "referer.evaluate(resolver).toString()");
            linkedHashMap.put("Referer", string);
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: b */
    public void m121410b(DivAction action, ExpressionResolver resolver) {
        Intrinsics.m151744j(action, "action");
        Intrinsics.m151744j(resolver, "resolver");
        Expression expression = action.logUrl;
        Uri uri = expression != null ? (Uri) expression.mo124184c(resolver) : null;
        if (uri != null) {
            SendBeaconManager sendBeaconManager = (SendBeaconManager) this.sendBeaconManagerLazy.get();
            if (sendBeaconManager != null) {
                sendBeaconManager.m119894a(uri, m121408e(action, resolver), action.payload);
                return;
            }
            KAssert kAssert = KAssert.f135472a;
            if (Assert.m123228q()) {
                Assert.m123222k("SendBeaconManager was not configured");
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m121411c(DivAction action, ExpressionResolver resolver) {
        Intrinsics.m151744j(action, "action");
        Intrinsics.m151744j(resolver, "resolver");
        Expression expression = action.logUrl;
        Uri uri = expression != null ? (Uri) expression.mo124184c(resolver) : null;
        if (!this.isTapBeaconsEnabled || uri == null) {
            return;
        }
        SendBeaconManager sendBeaconManager = (SendBeaconManager) this.sendBeaconManagerLazy.get();
        if (sendBeaconManager != null) {
            sendBeaconManager.m119894a(uri, m121408e(action, resolver), action.payload);
            return;
        }
        KAssert kAssert = KAssert.f135472a;
        if (Assert.m123228q()) {
            Assert.m123222k("SendBeaconManager was not configured");
        }
    }

    /* JADX INFO: renamed from: d */
    public void m121412d(DivSightAction action, ExpressionResolver resolver) {
        Uri uri;
        Intrinsics.m151744j(action, "action");
        Intrinsics.m151744j(resolver, "resolver");
        Expression url = action.getUrl();
        if (url == null || (uri = (Uri) url.mo124184c(resolver)) == null || m121407a(uri.getScheme()) || !this.isVisibilityBeaconsEnabled) {
            return;
        }
        SendBeaconManager sendBeaconManager = (SendBeaconManager) this.sendBeaconManagerLazy.get();
        if (sendBeaconManager != null) {
            sendBeaconManager.m119894a(uri, m121409f(action, resolver), action.getPayload());
            return;
        }
        KAssert kAssert = KAssert.f135472a;
        if (Assert.m123228q()) {
            Assert.m123222k("SendBeaconManager was not configured");
        }
    }
}
