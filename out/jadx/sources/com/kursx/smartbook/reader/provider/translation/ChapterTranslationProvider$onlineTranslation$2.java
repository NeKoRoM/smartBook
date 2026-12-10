package com.kursx.smartbook.reader.provider.translation;

import androidx.appcompat.widget.AppCompatImageView;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.entities.Translator;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.server.ServerTranslation;
import com.kursx.smartbook.shared.R;
import com.kursx.smartbook.strings.StringRes;
import com.kursx.smartbook.strings.StringResKt;
import com.kursx.smartbook.translation.TranslationManager;
import com.kursx.smartbook.translation.TranslationType;
import com.kursx.smartbook.translation.handler.TranslationResponseHandler;
import com.kursx.smartbook.translation.handler.TranslationResponseHandlerKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Semaphore;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.reader.provider.translation.ChapterTranslationProvider$onlineTranslation$2", m151441f = "ChapterTranslationProvider.kt", m151442l = {IronSourceConstants.TEST_SUITE_OPENED_SUCCESSFULLY, 58}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class ChapterTranslationProvider$onlineTranslation$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {

    /* JADX INFO: renamed from: l */
    Object f114035l;

    /* JADX INFO: renamed from: m */
    Object f114036m;

    /* JADX INFO: renamed from: n */
    Object f114037n;

    /* JADX INFO: renamed from: o */
    Object f114038o;

    /* JADX INFO: renamed from: p */
    Object f114039p;

    /* JADX INFO: renamed from: q */
    Object f114040q;

    /* JADX INFO: renamed from: r */
    Object f114041r;

    /* JADX INFO: renamed from: s */
    int f114042s;

    /* JADX INFO: renamed from: t */
    final /* synthetic */ ChapterTranslationProvider f114043t;

    /* JADX INFO: renamed from: u */
    final /* synthetic */ String f114044u;

    /* JADX INFO: renamed from: v */
    final /* synthetic */ Direction f114045v;

    /* JADX INFO: renamed from: w */
    final /* synthetic */ TranslationType f114046w;

    /* JADX INFO: renamed from: x */
    final /* synthetic */ AppCompatImageView f114047x;

    /* JADX INFO: renamed from: y */
    final /* synthetic */ BookEntity f114048y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChapterTranslationProvider$onlineTranslation$2(ChapterTranslationProvider chapterTranslationProvider, String str, Direction direction, TranslationType translationType, AppCompatImageView appCompatImageView, BookEntity bookEntity, Continuation continuation) {
        super(2, continuation);
        this.f114043t = chapterTranslationProvider;
        this.f114044u = str;
        this.f114045v = direction;
        this.f114046w = translationType;
        this.f114047x = appCompatImageView;
        this.f114048y = bookEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ChapterTranslationProvider$onlineTranslation$2(this.f114043t, this.f114044u, this.f114045v, this.f114046w, this.f114047x, this.f114048y, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ChapterTranslationProvider$onlineTranslation$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00c0 A[Catch: all -> 0x00d0, TRY_LEAVE, TryCatch #0 {all -> 0x00d0, blocks: (B:24:0x00bb, B:26:0x00c0, B:31:0x00d4, B:33:0x00e8, B:20:0x00b3), top: B:40:0x00b3 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00d4 A[Catch: all -> 0x00d0, TRY_ENTER, TryCatch #0 {all -> 0x00d0, blocks: (B:24:0x00bb, B:26:0x00c0, B:31:0x00d4, B:33:0x00e8, B:20:0x00b3), top: B:40:0x00b3 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00e8 A[Catch: all -> 0x00d0, TRY_LEAVE, TryCatch #0 {all -> 0x00d0, blocks: (B:24:0x00bb, B:26:0x00c0, B:31:0x00d4, B:33:0x00e8, B:20:0x00b3), top: B:40:0x00b3 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Semaphore semaphore;
        ChapterTranslationProvider chapterTranslationProvider;
        String str;
        Direction direction;
        TranslationType translationType;
        AppCompatImageView appCompatImageView;
        BookEntity bookEntity;
        Semaphore semaphore2;
        Semaphore semaphore3;
        TranslationManager translationManager;
        String filename;
        Object objM110145K;
        ChapterTranslationProvider chapterTranslationProvider2;
        ServerTranslation serverTranslation;
        String strM110471a;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f114042s;
        try {
            try {
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    Semaphore semaphore4 = this.f114043t.semaphore;
                    ChapterTranslationProvider chapterTranslationProvider3 = this.f114043t;
                    String str2 = this.f114044u;
                    Direction direction2 = this.f114045v;
                    TranslationType translationType2 = this.f114046w;
                    AppCompatImageView appCompatImageView2 = this.f114047x;
                    BookEntity bookEntity2 = this.f114048y;
                    this.f114035l = semaphore4;
                    this.f114036m = chapterTranslationProvider3;
                    this.f114037n = str2;
                    this.f114038o = direction2;
                    this.f114039p = translationType2;
                    this.f114040q = appCompatImageView2;
                    this.f114041r = bookEntity2;
                    this.f114042s = 1;
                    if (semaphore4.mo159738c(this) == objF) {
                        return objF;
                    }
                    semaphore = semaphore4;
                    chapterTranslationProvider = chapterTranslationProvider3;
                    str = str2;
                    direction = direction2;
                    translationType = translationType2;
                    appCompatImageView = appCompatImageView2;
                    bookEntity = bookEntity2;
                } else {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        chapterTranslationProvider2 = (ChapterTranslationProvider) this.f114036m;
                        semaphore3 = (Semaphore) this.f114035l;
                        try {
                            ResultKt.m150695b(obj);
                            semaphore2 = semaphore3;
                            objM110145K = obj;
                            serverTranslation = (ServerTranslation) objM110145K;
                            if (serverTranslation == null) {
                                String strInvoke = chapterTranslationProvider2.stringResource.invoke(R.string.f117894v7, new Object[0]);
                                semaphore2.release();
                                return strInvoke;
                            }
                            strM110471a = TranslationResponseHandler.DefaultImpls.m110471a(TranslationResponseHandlerKt.m110472a(Translator.INSTANCE.m102627a(serverTranslation.getTranslator())), serverTranslation, null, 2, null);
                            if (strM110471a == null) {
                                strM110471a = StringResKt.m109984b(StringRes.translation_not_found, new Object[0]);
                            }
                            semaphore2.release();
                            return strM110471a;
                        } catch (Throwable th) {
                            th = th;
                            semaphore3.release();
                            throw th;
                        }
                    }
                    bookEntity = (BookEntity) this.f114041r;
                    AppCompatImageView appCompatImageView3 = (AppCompatImageView) this.f114040q;
                    TranslationType translationType3 = (TranslationType) this.f114039p;
                    Direction direction3 = (Direction) this.f114038o;
                    String str3 = (String) this.f114037n;
                    ChapterTranslationProvider chapterTranslationProvider4 = (ChapterTranslationProvider) this.f114036m;
                    Semaphore semaphore5 = (Semaphore) this.f114035l;
                    ResultKt.m150695b(obj);
                    chapterTranslationProvider = chapterTranslationProvider4;
                    semaphore = semaphore5;
                    appCompatImageView = appCompatImageView3;
                    str = str3;
                    translationType = translationType3;
                    direction = direction3;
                }
                objM110145K = translationManager.m110145K(str, direction, translationType, (16 & 8) != 0 ? null : appCompatImageView, (16 & 16) != 0, (16 & 32) != 0 ? null : filename, (16 & 64) != 0 ? null : null, this);
                if (objM110145K == objF) {
                    return objF;
                }
                chapterTranslationProvider2 = chapterTranslationProvider;
                serverTranslation = (ServerTranslation) objM110145K;
                if (serverTranslation == null) {
                    String strInvoke2 = chapterTranslationProvider2.stringResource.invoke(R.string.f117894v7, new Object[0]);
                    semaphore2.release();
                    return strInvoke2;
                }
                strM110471a = TranslationResponseHandler.DefaultImpls.m110471a(TranslationResponseHandlerKt.m110472a(Translator.INSTANCE.m102627a(serverTranslation.getTranslator())), serverTranslation, null, 2, null);
                if (strM110471a == null) {
                    strM110471a = StringResKt.m109984b(StringRes.translation_not_found, new Object[0]);
                }
                semaphore2.release();
                return strM110471a;
            } catch (Throwable th2) {
                th = th2;
                semaphore3 = semaphore2;
                semaphore3.release();
                throw th;
            }
            translationManager = chapterTranslationProvider.getTranslationManager();
            filename = bookEntity.getFilename();
            this.f114035l = semaphore;
            this.f114036m = chapterTranslationProvider;
            this.f114037n = null;
            this.f114038o = null;
            this.f114039p = null;
            this.f114040q = null;
            this.f114041r = null;
            this.f114042s = 2;
            semaphore2 = semaphore;
        } catch (Throwable th3) {
            th = th3;
            semaphore2 = semaphore;
        }
    }
}
