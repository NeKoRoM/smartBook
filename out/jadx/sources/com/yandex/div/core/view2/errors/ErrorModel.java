package com.yandex.div.core.view2.errors;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.core.Disposable;
import com.yandex.div.core.view2.Binding;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div.data.Variable;
import com.yandex.div.internal.util.JsonNode;
import com.yandex.div.json.ParsingException;
import com.yandex.div2.DivData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001f\u001a\u00020\u001e2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00180\u001b¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u0018¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u0018¢\u0006\u0004\b#\u0010\"J\r\u0010$\u001a\u00020\u000b¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R&\u0010-\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00180\u001b0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020\t0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00100R\u0018\u00105\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R2\u00109\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0004\u0012\u00020\u0018068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R$\u0010>\u001a\u00020\u001c2\u0006\u0010:\u001a\u00020\u001c8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u0019\u0010;\"\u0004\b<\u0010=¨\u0006?"}, m150671d2 = {"Lcom/yandex/div/core/view2/errors/ErrorModel;", "", "Lcom/yandex/div/core/view2/errors/ErrorCollectors;", "errorCollectors", "Lcom/yandex/div/core/view2/Div2View;", "div2View", "<init>", "(Lcom/yandex/div/core/view2/errors/ErrorCollectors;Lcom/yandex/div/core/view2/Div2View;)V", "", "", "errors", "", CampaignEx.JSON_KEY_AD_K, "(Ljava/util/List;)Ljava/lang/String;", "currentWarnings", "r", "Lorg/json/JSONObject;", "i", "()Lorg/json/JSONObject;", "Lorg/json/JSONArray;", "j", "()Lorg/json/JSONArray;", "Lcom/yandex/div/core/view2/Binding;", "binding", "", "h", "(Lcom/yandex/div/core/view2/Binding;)V", "Lkotlin/Function1;", "Lcom/yandex/div/core/view2/errors/ErrorViewModel;", "observer", "Lcom/yandex/div/core/Disposable;", C13832nb.f102296q, "(Lkotlin/jvm/functions/Function1;)Lcom/yandex/div/core/Disposable;", CampaignEx.JSON_KEY_AD_Q, "()V", "m", "l", "()Ljava/lang/String;", "a", "Lcom/yandex/div/core/view2/errors/ErrorCollectors;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/core/view2/Div2View;", "", "c", "Ljava/util/Set;", "observers", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/util/List;", "currentErrors", "e", "f", "Lcom/yandex/div/core/Disposable;", "existingSubscription", "Lkotlin/Function2;", "g", "Lkotlin/jvm/functions/Function2;", "updateOnErrors", "value", "Lcom/yandex/div/core/view2/errors/ErrorViewModel;", TtmlNode.TAG_P, "(Lcom/yandex/div/core/view2/errors/ErrorViewModel;)V", "state", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class ErrorModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ErrorCollectors errorCollectors;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Div2View div2View;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Set observers;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final List currentErrors;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final List currentWarnings;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private Disposable existingSubscription;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Function2 updateOnErrors;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private ErrorViewModel state;

    public ErrorModel(ErrorCollectors errorCollectors, Div2View div2View) {
        Intrinsics.m151744j(errorCollectors, "errorCollectors");
        Intrinsics.m151744j(div2View, "div2View");
        this.errorCollectors = errorCollectors;
        this.div2View = div2View;
        this.observers = new LinkedHashSet();
        this.currentErrors = new ArrayList();
        this.currentWarnings = new ArrayList();
        this.updateOnErrors = new Function2<List<? extends Throwable>, List<? extends Throwable>, Unit>() { // from class: com.yandex.div.core.view2.errors.ErrorModel$updateOnErrors$1
            {
                super(2);
            }

            /* JADX INFO: renamed from: b */
            public final void m122405b(List errors, List warnings) {
                Intrinsics.m151744j(errors, "errors");
                Intrinsics.m151744j(warnings, "warnings");
                List list = this.f134053g.currentErrors;
                list.clear();
                list.addAll(CollectionsKt.m151109W0(errors));
                List list2 = this.f134053g.currentWarnings;
                list2.clear();
                list2.addAll(CollectionsKt.m151109W0(warnings));
                ErrorModel errorModel = this.f134053g;
                ErrorViewModel errorViewModel = errorModel.state;
                int size = this.f134053g.currentErrors.size();
                ErrorModel errorModel2 = this.f134053g;
                String strM122395k = errorModel2.m122395k(errorModel2.currentErrors);
                int size2 = this.f134053g.currentWarnings.size();
                ErrorModel errorModel3 = this.f134053g;
                errorModel.m122397p(ErrorViewModel.m122419b(errorViewModel, false, size, size2, strM122395k, errorModel3.m122398r(errorModel3.currentWarnings), 1, null));
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                m122405b((List) obj, (List) obj2);
                return Unit.f175455a;
            }
        };
        this.state = new ErrorViewModel(false, 0, 0, null, null, 31, null);
    }

    /* JADX INFO: renamed from: i */
    private final JSONObject m122393i() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("templates", new JSONObject());
        DivData divData = this.div2View.getDivData();
        jSONObject.put("card", divData != null ? divData.mo124139u() : null);
        jSONObject.put("variables", m122394j());
        return jSONObject;
    }

    /* JADX INFO: renamed from: j */
    private final JSONArray m122394j() {
        JSONArray jSONArray = new JSONArray();
        Iterator it = this.div2View.getDiv2Component().mo120192y().m120453d().iterator();
        while (it.hasNext()) {
            jSONArray.put(((Variable) it.next()).m122826n());
        }
        Iterator it2 = this.div2View.getDiv2Component().mo120177j().m120463b().iterator();
        while (it2.hasNext()) {
            jSONArray.put(((Variable) it2.next()).m122826n());
        }
        return jSONArray;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public final String m122395k(List errors) {
        return "Last 25 errors:\n" + CollectionsKt.m151091E0(CollectionsKt.m151119f1(errors, 25), "\n", null, null, 0, null, new Function1<Throwable, CharSequence>() { // from class: com.yandex.div.core.view2.errors.ErrorModel$errorsToDetails$errorsList$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(Throwable it) {
                Intrinsics.m151744j(it, "it");
                if (!(it instanceof ParsingException)) {
                    return " - " + ErrorVisualMonitorKt.m122432b(it);
                }
                return " - " + ((ParsingException) it).getReason() + ": " + ErrorVisualMonitorKt.m122432b(it);
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final void m122396o(ErrorModel this$0, Function1 observer) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(observer, "$observer");
        this$0.observers.remove(observer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public final void m122397p(ErrorViewModel errorViewModel) {
        this.state = errorViewModel;
        Iterator it = this.observers.iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(errorViewModel);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public final String m122398r(List currentWarnings) {
        return "Last 25 warnings:\n" + CollectionsKt.m151091E0(CollectionsKt.m151119f1(currentWarnings, 25), "\n", null, null, 0, null, new Function1<Throwable, CharSequence>() { // from class: com.yandex.div.core.view2.errors.ErrorModel$warningsToDetails$warningsList$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(Throwable it) {
                Intrinsics.m151744j(it, "it");
                return " - " + ErrorVisualMonitorKt.m122432b(it);
            }
        }, 30, null);
    }

    /* JADX INFO: renamed from: h */
    public final void m122399h(Binding binding) {
        Intrinsics.m151744j(binding, "binding");
        Disposable disposable = this.existingSubscription;
        if (disposable != null) {
            disposable.close();
        }
        this.existingSubscription = this.errorCollectors.m122383a(binding.getTag(), binding.getData()).m122382h(this.updateOnErrors);
    }

    /* JADX INFO: renamed from: l */
    public final String m122400l() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (this.currentErrors.size() > 0) {
            JSONArray jSONArray = new JSONArray();
            for (Throwable th : this.currentErrors) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(PglCryptUtils.KEY_MESSAGE, ErrorVisualMonitorKt.m122432b(th));
                jSONObject2.put("stacktrace", ExceptionsKt.m150663b(th));
                if (th instanceof ParsingException) {
                    ParsingException parsingException = (ParsingException) th;
                    jSONObject2.put("reason", parsingException.getReason());
                    JsonNode source = parsingException.getSource();
                    jSONObject2.put("json_source", source != null ? source.mo123533a() : null);
                    jSONObject2.put("json_summary", parsingException.getJsonSummary());
                }
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("errors", jSONArray);
        }
        if (this.currentWarnings.size() > 0) {
            JSONArray jSONArray2 = new JSONArray();
            for (Throwable th2 : this.currentWarnings) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("warning_message", th2.getMessage());
                jSONObject3.put("stacktrace", ExceptionsKt.m150663b(th2));
                jSONArray2.put(jSONObject3);
            }
            jSONObject.put("warnings", jSONArray2);
        }
        jSONObject.put("card", m122393i());
        String string = jSONObject.toString(4);
        Intrinsics.m151743i(string, "results.toString(/*indentSpaces*/ 4)");
        return string;
    }

    /* JADX INFO: renamed from: m */
    public final void m122401m() {
        m122397p(ErrorViewModel.m122419b(this.state, false, 0, 0, null, null, 30, null));
    }

    /* JADX INFO: renamed from: n */
    public final Disposable m122402n(final Function1 observer) {
        Intrinsics.m151744j(observer, "observer");
        this.observers.add(observer);
        observer.invoke(this.state);
        return new Disposable() { // from class: com.yandex.div.core.view2.errors.d
            @Override // com.yandex.div.core.Disposable, java.lang.AutoCloseable, java.io.Closeable
            public final void close() {
                ErrorModel.m122396o(this.f134080b, observer);
            }
        };
    }

    /* JADX INFO: renamed from: q */
    public final void m122403q() {
        m122397p(ErrorViewModel.m122419b(this.state, true, 0, 0, null, null, 30, null));
    }
}
