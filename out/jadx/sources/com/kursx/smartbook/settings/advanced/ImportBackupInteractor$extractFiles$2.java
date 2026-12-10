package com.kursx.smartbook.settings.advanced;

import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import net.lingala.zip4j.core.ZipFile;
import net.lingala.zip4j.model.FileHeader;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u001e\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u00020\u0001*\u00020\u0004H\n"}, m150671d2 = {"<anonymous>", "Lkotlin/Pair;", "Ljava/io/File;", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.settings.advanced.ImportBackupInteractor$extractFiles$2", m151441f = "ImportBackupInteractor.kt", m151442l = {}, m151443m = "invokeSuspend")
final class ImportBackupInteractor$extractFiles$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends File, ? extends File>>, Object> {

    /* JADX INFO: renamed from: l */
    int f115850l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ ImportBackupInteractor f115851m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ZipFile f115852n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ImportBackupInteractor$extractFiles$2(ImportBackupInteractor importBackupInteractor, ZipFile zipFile, Continuation continuation) {
        super(2, continuation);
        this.f115851m = importBackupInteractor;
        this.f115852n = zipFile;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ImportBackupInteractor$extractFiles$2(this.f115851m, this.f115852n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ImportBackupInteractor$extractFiles$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        IntrinsicsKt.m151432f();
        if (this.f115850l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        File databasePath = this.f115851m.context.getDatabasePath("old_db.sqlite");
        File databasePath2 = this.f115851m.context.getDatabasePath("new_db.sqlite");
        databasePath.delete();
        databasePath2.delete();
        for (Object obj2 : this.f115852n.m161201l()) {
            Intrinsics.m151742h(obj2, "null cannot be cast to non-null type net.lingala.zip4j.model.FileHeader");
            FileHeader fileHeader = (FileHeader) obj2;
            if (Intrinsics.m151739e(fileHeader.m161349l(), "smartbook")) {
                this.f115852n.m161199j(fileHeader.m161349l(), databasePath.getParent(), null, "old_db.sqlite");
            } else if (Intrinsics.m151739e(fileHeader.m161349l(), "smart_book.room.db") || Intrinsics.m151739e(fileHeader.m161349l(), "new_db.sqlite")) {
                this.f115852n.m161199j(fileHeader.m161349l(), databasePath2.getParent(), null, "new_db.sqlite");
            } else {
                String strM161349l = fileHeader.m161349l();
                Intrinsics.m151743i(strM161349l, "getFileName(...)");
                if (!StringExtensionsKt.m108764c(strM161349l, ".xml")) {
                    ZipFile zipFile = this.f115852n;
                    String strM161349l2 = fileHeader.m161349l();
                    String parent = this.f115851m.directoriesManager.getFilesDir().getParent();
                    Intrinsics.m151741g(parent);
                    String strM161349l3 = fileHeader.m161349l();
                    Intrinsics.m151743i(strM161349l3, "getFileName(...)");
                    String str = parent + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + StringsKt.m158040m1(strM161349l3, UnityAdsConstants.DefaultUrls.AD_ASSET_PATH, null, 2, null);
                    String strM161349l4 = fileHeader.m161349l();
                    Intrinsics.m151743i(strM161349l4, "getFileName(...)");
                    zipFile.m161199j(strM161349l2, str, null, StringsKt.m158024e1(strM161349l4, UnityAdsConstants.DefaultUrls.AD_ASSET_PATH, null, 2, null));
                }
            }
        }
        return TuplesKt.m150704a(databasePath, databasePath2);
    }
}
