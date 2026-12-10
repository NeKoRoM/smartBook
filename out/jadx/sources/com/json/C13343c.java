package com.json;

import com.json.sdk.utils.IronSourceStorageUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.c */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B<\u0012\u0006\u0010\r\u001a\u00020\n\u0012\u0006\u0010\u0012\u001a\u00020\u000e\u0012\u0006\u0010\u0017\u001a\u00020\u0013\u0012\u0018\u0010\u001e\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0019\u0012\u0004\u0012\u00020\u00060\u0018ø\u0001\u0000¢\u0006\u0004\b$\u0010%J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\t\u001a\u00020\bH\u0016R\u001a\u0010\r\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000b\u001a\u0004\b\u0005\u0010\fR\u001a\u0010\u0012\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u001a\u0010\u0017\u001a\u00020\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R/\u0010\u001e\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0019\u0012\u0004\u0012\u00020\u00060\u00188\u0016X\u0096\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\"\u0010\u0004\u001a\u00020\u00038\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b\u000f\u0010#\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006&"}, m150671d2 = {"Lcom/ironsource/c;", "Lcom/ironsource/sa;", "Lorg/json/JSONObject;", "Lcom/ironsource/zf;", C14170v8.h.f104164b, "c", "", "a", "Lcom/ironsource/rf;", "error", "Lcom/ironsource/ic;", "Lcom/ironsource/ic;", "()Lcom/ironsource/ic;", C13474fc.c.f100189a, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "()Ljava/lang/String;", "destinationPath", "Lcom/ironsource/de;", "Lcom/ironsource/de;", CampaignEx.JSON_KEY_AD_K, "()Lcom/ironsource/de;", "downloadManager", "Lkotlin/Function1;", "Lkotlin/Result;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/jvm/functions/Function1;", "i", "()Lkotlin/jvm/functions/Function1;", "onFinish", "e", "Lcom/ironsource/zf;", "j", "()Lcom/ironsource/zf;", "(Lcom/ironsource/zf;)V", "<init>", "(Lcom/ironsource/ic;Ljava/lang/String;Lcom/ironsource/de;Lkotlin/jvm/functions/Function1;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13343c implements InterfaceC14016sa<JSONObject> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13585ic fileUrl;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final String destinationPath;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13395de downloadManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final Function1<Result<? extends JSONObject>, Unit> onFinish;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private C14325zf file;

    /* JADX WARN: Multi-variable type inference failed */
    public C13343c(@NotNull InterfaceC13585ic fileUrl, @NotNull String destinationPath, @NotNull InterfaceC13395de downloadManager, @NotNull Function1<? super Result<? extends JSONObject>, Unit> onFinish) {
        Intrinsics.m151744j(fileUrl, "fileUrl");
        Intrinsics.m151744j(destinationPath, "destinationPath");
        Intrinsics.m151744j(downloadManager, "downloadManager");
        Intrinsics.m151744j(onFinish, "onFinish");
        this.fileUrl = fileUrl;
        this.destinationPath = destinationPath;
        this.downloadManager = downloadManager;
        this.onFinish = onFinish;
        this.file = new C14325zf(getDestinationPath(), C14170v8.f103969h);
    }

    /* JADX INFO: renamed from: c */
    private final JSONObject m93774c(C14325zf file) {
        return new JSONObject(IronSourceStorageUtils.readFile(file));
    }

    @Override // com.json.InterfaceC13559hn
    /* JADX INFO: renamed from: a */
    public void mo93775a(@NotNull C14325zf file) {
        Intrinsics.m151744j(file, "file");
        if (Intrinsics.m151739e(file.getName(), C14170v8.f103969h)) {
            try {
                mo93781i().invoke(Result.m150684a(Result.m150685b(m93774c(file))));
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
                Function1<Result<? extends JSONObject>, Unit> function1Mo93781i = mo93781i();
                Result.Companion companion = Result.INSTANCE;
                function1Mo93781i.invoke(Result.m150684a(Result.m150685b(ResultKt.m150694a(e3))));
            }
        }
    }

    @Override // com.json.InterfaceC13559hn
    /* JADX INFO: renamed from: a */
    public void mo93776a(@Nullable C14325zf file, @NotNull C13984rf error) {
        Intrinsics.m151744j(error, "error");
        Function1<Result<? extends JSONObject>, Unit> function1Mo93781i = mo93781i();
        Result.Companion companion = Result.INSTANCE;
        function1Mo93781i.invoke(Result.m150684a(Result.m150685b(ResultKt.m150694a(new Exception("Unable to download abTestMap.json: " + error.m97735b())))));
    }

    @Override // com.json.InterfaceC14016sa
    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public String getDestinationPath() {
        return this.destinationPath;
    }

    @Override // com.json.InterfaceC14016sa
    /* JADX INFO: renamed from: b */
    public void mo93778b(@NotNull C14325zf c14325zf) {
        Intrinsics.m151744j(c14325zf, "<set-?>");
        this.file = c14325zf;
    }

    @Override // com.json.InterfaceC14016sa
    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public InterfaceC13585ic getFileUrl() {
        return this.fileUrl;
    }

    @Override // com.json.InterfaceC14016sa
    /* JADX INFO: renamed from: h */
    public /* synthetic */ boolean mo93780h() {
        return o00.m97182a(this);
    }

    @Override // com.json.InterfaceC14016sa
    @NotNull
    /* JADX INFO: renamed from: i */
    public Function1<Result<? extends JSONObject>, Unit> mo93781i() {
        return this.onFinish;
    }

    @Override // com.json.InterfaceC14016sa
    @NotNull
    /* JADX INFO: renamed from: j, reason: from getter */
    public C14325zf getFile() {
        return this.file;
    }

    @Override // com.json.InterfaceC14016sa
    @NotNull
    /* JADX INFO: renamed from: k, reason: from getter */
    public InterfaceC13395de getDownloadManager() {
        return this.downloadManager;
    }

    @Override // com.json.InterfaceC14016sa
    /* JADX INFO: renamed from: l */
    public /* synthetic */ void mo93784l() {
        o00.m97183b(this);
    }
}
