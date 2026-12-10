package com.kursx.smartbook.chapters;

import android.content.Intent;
import com.afollestad.materialdialogs.MaterialDialog;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.shared.BaseActivity;
import com.kursx.smartbook.shared.extensions.ActivityExtensionsKt;
import java.io.File;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.chapters.ChaptersViewModel$share$1", m151441f = "ChaptersViewModel.kt", m151442l = {48, 49}, m151443m = "invokeSuspend")
final class ChaptersViewModel$share$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f106721l;

    /* JADX INFO: renamed from: m */
    Object f106722m;

    /* JADX INFO: renamed from: n */
    Object f106723n;

    /* JADX INFO: renamed from: o */
    Object f106724o;

    /* JADX INFO: renamed from: p */
    int f106725p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ BookEntity f106726q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ ChaptersViewModel f106727r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ BaseActivity f106728s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChaptersViewModel$share$1(BookEntity bookEntity, ChaptersViewModel chaptersViewModel, BaseActivity baseActivity, Continuation continuation) {
        super(2, continuation);
        this.f106726q = bookEntity;
        this.f106727r = chaptersViewModel;
        this.f106728s = baseActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ChaptersViewModel$share$1(this.f106726q, this.f106727r, this.f106728s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ChaptersViewModel$share$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:33:0x0109  */
    /* JADX WARN: Code duplicated, block: B:37:0x012a  */
    /* JADX WARN: Instruction removed from duplicated block: B:33:0x0109, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:37:0x012a, please report this as an issue */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MaterialDialog materialDialog;
        Object value;
        BaseActivity baseActivity;
        ChaptersViewModel chaptersViewModel;
        MaterialDialog materialDialog2;
        BaseActivity baseActivity2;
        Throwable thM150688e;
        Object value2;
        Throwable thM150688e2;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f106725p;
        if (i3 != 0) {
            if (i3 == 1) {
                materialDialog = (MaterialDialog) this.f106721l;
                ResultKt.m150695b(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                baseActivity = (BaseActivity) this.f106724o;
                chaptersViewModel = (ChaptersViewModel) this.f106723n;
                value = this.f106722m;
                materialDialog2 = (MaterialDialog) this.f106721l;
                ResultKt.m150695b(obj);
            }
            value2 = ((Result) obj).getValue();
            if (Result.m150691i(value2)) {
                chaptersViewModel.m100847l(baseActivity, (File) value2);
            }
            thM150688e2 = Result.m150688e(value2);
            if (thM150688e2 != null) {
                baseActivity.mo102099r("Download Error: " + thM150688e2.getMessage());
            }
            materialDialog = materialDialog2;
            baseActivity2 = this.f106728s;
            thM150688e = Result.m150688e(value);
            if (thM150688e != null) {
                baseActivity2.mo102099r("Upload Error " + thM150688e.getMessage());
            }
            materialDialog.dismiss();
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        if (this.f106726q.m101675H()) {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("text/plain");
            String url = this.f106727r.remoteConfig.getUrl();
            String filename = this.f106726q.getFilename();
            if (StringsKt.m157980z(filename, ".sb", false, 2, null)) {
                filename = filename + "2";
            }
            intent.putExtra("android.intent.extra.TEXT", url + "/books/book/" + ((Object) filename));
            BaseActivity baseActivity3 = this.f106728s;
            baseActivity3.startActivity(Intent.createChooser(intent, baseActivity3.getString(com.kursx.smartbook.shared.R.string.f117675Y)));
        } else if (this.f106726q.m101676I()) {
            MaterialDialog materialDialogM108703j = ActivityExtensionsKt.m108703j(this.f106728s);
            TxtBookUploader txtBookUploader = this.f106727r.uploader;
            BookEntity bookEntity = this.f106726q;
            this.f106721l = materialDialogM108703j;
            this.f106725p = 1;
            Object objInvoke = txtBookUploader.invoke(bookEntity, this);
            if (objInvoke == objF) {
                return objF;
            }
            materialDialog = materialDialogM108703j;
            obj = objInvoke;
        } else {
            ChaptersViewModel chaptersViewModel2 = this.f106727r;
            chaptersViewModel2.m100847l(this.f106728s, chaptersViewModel2.filesManager.m101111f(this.f106726q.getFilename()));
        }
        return Unit.f175455a;
        value = ((Result) obj).getValue();
        ChaptersViewModel chaptersViewModel3 = this.f106727r;
        BookEntity bookEntity2 = this.f106726q;
        BaseActivity baseActivity4 = this.f106728s;
        if (Result.m150691i(value)) {
            Sb2BookDownloader sb2BookDownloader = chaptersViewModel3.downloader;
            this.f106721l = materialDialog;
            this.f106722m = value;
            this.f106723n = chaptersViewModel3;
            this.f106724o = baseActivity4;
            this.f106725p = 2;
            Object objInvoke2 = sb2BookDownloader.invoke(bookEntity2, this);
            if (objInvoke2 == objF) {
                return objF;
            }
            baseActivity = baseActivity4;
            MaterialDialog materialDialog3 = materialDialog;
            chaptersViewModel = chaptersViewModel3;
            obj = objInvoke2;
            materialDialog2 = materialDialog3;
            value2 = ((Result) obj).getValue();
            if (Result.m150691i(value2)) {
                chaptersViewModel.m100847l(baseActivity, (File) value2);
            }
            thM150688e2 = Result.m150688e(value2);
            if (thM150688e2 != null) {
                baseActivity.mo102099r("Download Error: " + thM150688e2.getMessage());
            }
            materialDialog = materialDialog2;
        }
        baseActivity2 = this.f106728s;
        thM150688e = Result.m150688e(value);
        if (thM150688e != null) {
            baseActivity2.mo102099r("Upload Error " + thM150688e.getMessage());
        }
        materialDialog.dismiss();
        return Unit.f175455a;
    }
}
