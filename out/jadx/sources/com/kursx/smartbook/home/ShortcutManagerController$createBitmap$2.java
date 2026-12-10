package com.kursx.smartbook.home;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Icon;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.p211db.table.BookEntity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "Landroid/graphics/drawable/Icon;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.home.ShortcutManagerController$createBitmap$2", m151441f = "ShortcutManagerController.kt", m151442l = {}, m151443m = "invokeSuspend")
final class ShortcutManagerController$createBitmap$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Icon>, Object> {

    /* JADX INFO: renamed from: l */
    int f109819l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ FilesManager f109820m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ BookEntity f109821n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Context f109822o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ShortcutManagerController$createBitmap$2(FilesManager filesManager, BookEntity bookEntity, Context context, Continuation continuation) {
        super(2, continuation);
        this.f109820m = filesManager;
        this.f109821n = bookEntity;
        this.f109822o = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ShortcutManagerController$createBitmap$2(this.f109820m, this.f109821n, this.f109822o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ShortcutManagerController$createBitmap$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Icon iconCreateWithBitmap;
        IntrinsicsKt.m151432f();
        if (this.f109819l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(this.f109820m.m101115k(this.f109821n.m101719x()).getAbsolutePath());
        if (bitmapDecodeFile != null && (iconCreateWithBitmap = Icon.createWithBitmap(bitmapDecodeFile)) != null) {
            return iconCreateWithBitmap;
        }
        Icon iconCreateWithResource = Icon.createWithResource(this.f109822o, com.kursx.smartbook.shared.R.drawable.f117416a);
        Intrinsics.m151743i(iconCreateWithResource, "createWithResource(...)");
        return iconCreateWithResource;
    }
}
