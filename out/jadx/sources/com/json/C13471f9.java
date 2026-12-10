package com.json;

import android.util.Log;
import com.json.sdk.utils.IronSourceStorageUtils;
import com.json.sdk.utils.SDKUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p400io.FilesKt;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.f9 */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001BD\u0012\u0006\u0010\u0011\u001a\u00020\u000f\u0012#\u0010\u0019\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u000b¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00150\u0012\u0012\u0006\u0010\u001d\u001a\u00020\u001a\u0012\u0006\u0010!\u001a\u00020\u001e¢\u0006\u0004\b3\u00104J \u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0006\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002J \u0010\f\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0002H\u0002ø\u0001\u0000¢\u0006\u0004\b\f\u0010\u0007J\u0010\u0010\u0006\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000bH\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016R\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0010R4\u0010\u0019\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u000b¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00150\u00128\u0006¢\u0006\f\n\u0004\b\f\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0017\u0010!\u001a\u00020\u001e8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001f\u001a\u0004\b\u001b\u0010 R\u001c\u0010%\u001a\n \"*\u0004\u0018\u00010\b0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010(\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00102\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010$\u0082\u0002\u0004\n\u0002\b\u0019¨\u00065"}, m150671d2 = {"Lcom/ironsource/f9;", "Lcom/ironsource/ae;", "Lkotlin/Result;", "Lorg/json/JSONObject;", "result", "", "a", "(Ljava/lang/Object;)V", "", "version", "Lcom/ironsource/e9;", "Lcom/ironsource/zf;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, C14170v8.h.f104164b, "", "Lcom/ironsource/c9;", "Lcom/ironsource/c9;", "config", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "", "Lkotlin/jvm/functions/Function1;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lkotlin/jvm/functions/Function1;", "onFinish", "Lcom/ironsource/de;", "c", "Lcom/ironsource/de;", "downloadManager", "Lcom/ironsource/k9;", "Lcom/ironsource/k9;", "()Lcom/ironsource/k9;", "currentTimeProvider", "kotlin.jvm.PlatformType", "e", "Ljava/lang/String;", "TAG", "f", "Lcom/ironsource/zf;", "htmlFile", "", "g", "J", "mLoadControllerStartTime", "Lcom/ironsource/vn;", "h", "Lcom/ironsource/vn;", "rootFolder", "i", "htmlBuildNumber", "<init>", "(Lcom/ironsource/c9;Lkotlin/jvm/functions/Function1;Lcom/ironsource/de;Lcom/ironsource/k9;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13471f9 implements InterfaceC13285ae {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final C13353c9 config;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final Function1<C14325zf, Object> onFinish;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13395de downloadManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13655k9 currentTimeProvider;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final String TAG;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private C14325zf htmlFile;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private long mLoadControllerStartTime;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private final C14185vn rootFolder;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private String htmlBuildNumber;

    /* JADX INFO: renamed from: com.ironsource.f9$a */
    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    /* synthetic */ class a extends FunctionReferenceImpl implements Function1<Result<? extends C14325zf>, Unit> {
        a(Object obj) {
            super(1, obj, C13471f9.class, "onHtmlDownloadFinished", "onHtmlDownloadFinished(Ljava/lang/Object;)V", 0);
        }

        /* JADX INFO: renamed from: a */
        public final void m94650a(@NotNull Object obj) {
            ((C13471f9) this.receiver).m94647b(obj);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m94650a(((Result) obj).getValue());
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.ironsource.f9$b */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    /* synthetic */ class b extends FunctionReferenceImpl implements Function1<Result<? extends JSONObject>, Unit> {
        b(Object obj) {
            super(1, obj, C13471f9.class, "onAbTestDownloadFinished", "onAbTestDownloadFinished(Ljava/lang/Object;)V", 0);
        }

        /* JADX INFO: renamed from: a */
        public final void m94651a(@NotNull Object obj) throws JSONException {
            ((C13471f9) this.receiver).m94645a(obj);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws JSONException {
            m94651a(((Result) obj).getValue());
            return Unit.f175455a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C13471f9(@NotNull C13353c9 config, @NotNull Function1<? super C14325zf, ? extends Object> onFinish, @NotNull InterfaceC13395de downloadManager, @NotNull InterfaceC13655k9 currentTimeProvider) {
        Intrinsics.m151744j(config, "config");
        Intrinsics.m151744j(onFinish, "onFinish");
        Intrinsics.m151744j(downloadManager, "downloadManager");
        Intrinsics.m151744j(currentTimeProvider, "currentTimeProvider");
        this.config = config;
        this.onFinish = onFinish;
        this.downloadManager = downloadManager;
        this.currentTimeProvider = currentTimeProvider;
        this.TAG = C13471f9.class.getSimpleName();
        this.htmlFile = new C14325zf(config.getCacheFolder(), "mobileController_0.html");
        this.mLoadControllerStartTime = currentTimeProvider.mo95675a();
        this.rootFolder = new C14185vn(config.getControllerUrl());
        this.htmlBuildNumber = "";
    }

    /* JADX INFO: renamed from: a */
    private final C13427e9 m94643a(String version) {
        return new C13427e9(new C13338bu(this.rootFolder, version), this.config.getCacheFolder() + "/mobileController_" + version + ".html", this.downloadManager, new a(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m94645a(Object result) throws JSONException {
        C13427e9 c13427e9M94643a;
        if (Result.m150690g(result)) {
            result = null;
        }
        JSONObject jSONObject = (JSONObject) result;
        if (jSONObject == null || Intrinsics.m151739e(jSONObject.optString("htmlBuildNumber"), "")) {
            c13427e9M94643a = m94643a("0");
        } else {
            SDKUtils.updateControllerConfig("abTestMap", jSONObject);
            String string = jSONObject.getString("htmlBuildNumber");
            Intrinsics.m151743i(string, "abTestMapAsJson.getString(\"htmlBuildNumber\")");
            this.htmlBuildNumber = string;
            c13427e9M94643a = m94643a(string);
            if (c13427e9M94643a.mo93780h()) {
                C14325zf c14325zf = c13427e9M94643a.getCom.ironsource.v8.h.b java.lang.String();
                this.htmlFile = c14325zf;
                this.onFinish.invoke(c14325zf);
                return;
            }
        }
        c13427e9M94643a.mo93784l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public final void m94647b(Object result) {
        if (Result.m150691i(result)) {
            C14325zf c14325zf = (C14325zf) (Result.m150690g(result) ? null : result);
            if (!Intrinsics.m151739e(c14325zf != null ? c14325zf.getAbsolutePath() : null, this.htmlFile.getAbsolutePath())) {
                try {
                    IronSourceStorageUtils.deleteFile(this.htmlFile);
                    Intrinsics.m151741g(c14325zf);
                    FilesKt.m151509o(c14325zf, this.htmlFile, true, 0, 4, null);
                } catch (Exception e3) {
                    C13582i9.m95343d().m95345a(e3);
                    Log.e(this.TAG, "Unable to copy downloaded mobileController.html to cache folder: " + e3.getMessage());
                }
                Intrinsics.m151741g(c14325zf);
                this.htmlFile = c14325zf;
            }
            new InterfaceC13390d9.b(this.config.getShouldUseVersionedFlow(), this.mLoadControllerStartTime, this.currentTimeProvider).mo94206a();
        } else {
            new InterfaceC13390d9.a(this.config.getShouldUseVersionedFlow()).mo94206a();
        }
        Function1<C14325zf, Object> function1 = this.onFinish;
        if (Result.m150690g(result)) {
            result = null;
        }
        function1.invoke(result);
    }

    @Override // com.json.InterfaceC13285ae
    /* JADX INFO: renamed from: a */
    public void mo93534a() {
        this.mLoadControllerStartTime = this.currentTimeProvider.mo95675a();
        new C13343c(new C13380d(this.rootFolder), this.config.getCacheFolder() + "/temp", this.downloadManager, new b(this)).mo93784l();
    }

    @Override // com.json.InterfaceC13285ae
    /* JADX INFO: renamed from: a */
    public boolean mo93535a(@NotNull C14325zf file) {
        Intrinsics.m151744j(file, "file");
        String name = file.getName();
        Intrinsics.m151743i(name, "file.name");
        return new Regex("mobileController(_\\d+)?\\.html").m157911i(name);
    }

    @Override // com.json.InterfaceC13285ae
    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public C14325zf getHtmlFile() {
        return this.htmlFile;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final InterfaceC13655k9 getCurrentTimeProvider() {
        return this.currentTimeProvider;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final Function1<C14325zf, Object> m94649d() {
        return this.onFinish;
    }
}
