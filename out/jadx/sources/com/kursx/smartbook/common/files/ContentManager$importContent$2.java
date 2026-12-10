package com.kursx.smartbook.common.files;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import java.io.File;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.p400io.CloseableKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "Ljava/io/File;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.common.files.ContentManager$importContent$2", m151441f = "ContentManager.kt", m151442l = {}, m151443m = "invokeSuspend")
final class ContentManager$importContent$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super File>, Object> {

    /* JADX INFO: renamed from: l */
    int f107102l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ Context f107103m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Uri f107104n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Function1 f107105o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ContentManager$importContent$2(Context context, Uri uri, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.f107103m = context;
        this.f107104n = uri;
        this.f107105o = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ContentManager$importContent$2(this.f107103m, this.f107104n, this.f107105o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ContentManager$importContent$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String string;
        IntrinsicsKt.m151432f();
        if (this.f107102l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Cursor cursorQuery = this.f107103m.getContentResolver().query(this.f107104n, null, null, null, null);
        Function1 function1 = this.f107105o;
        Context context = this.f107103m;
        Uri uri = this.f107104n;
        if (cursorQuery != null) {
            try {
                int columnIndex = cursorQuery.getColumnIndex("_display_name");
                if (columnIndex != -1 && cursorQuery.moveToFirst() && (string = cursorQuery.getString(columnIndex)) != null) {
                    File file = (File) function1.invoke(string);
                    objectRef.f175969b = file;
                    InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                    if (inputStreamOpenInputStream != null) {
                        try {
                            ContentManager.f107101a.m101079a(inputStreamOpenInputStream, file);
                            Unit unit = Unit.f175455a;
                            CloseableKt.m151481a(inputStreamOpenInputStream, null);
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                CloseableKt.m151481a(inputStreamOpenInputStream, th);
                                throw th2;
                            }
                        }
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    CloseableKt.m151481a(cursorQuery, th3);
                    throw th4;
                }
            }
        }
        Unit unit2 = Unit.f175455a;
        CloseableKt.m151481a(cursorQuery, null);
        return objectRef.f175969b;
    }
}
