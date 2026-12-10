package com.kursx.smartbook.p211db;

import android.database.Cursor;
import com.json.InterfaceC13347c3;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import java.io.Closeable;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.p400io.CloseableKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.db.NewDBImport$migrateKnownWords$2", m151441f = "NewDBImport.kt", m151442l = {InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL}, m151443m = "invokeSuspend")
final class NewDBImport$migrateKnownWords$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {

    /* JADX INFO: renamed from: l */
    Object f107701l;

    /* JADX INFO: renamed from: m */
    Object f107702m;

    /* JADX INFO: renamed from: n */
    int f107703n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ NewDBImport f107704o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ String f107705p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NewDBImport$migrateKnownWords$2(NewDBImport newDBImport, String str, Continuation continuation) {
        super(2, continuation);
        this.f107704o = newDBImport;
        this.f107705p = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new NewDBImport$migrateKnownWords$2(this.f107704o, this.f107705p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((NewDBImport$migrateKnownWords$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref.IntRef intRef;
        Closeable closeable;
        Throwable th;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f107703n;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            intRef = new Ref.IntRef();
            Cursor cursorRawQuery = this.f107704o.getReadableDatabase().rawQuery("SELECT * FROM known_word", null);
            String str = this.f107705p;
            NewDBImport newDBImport = this.f107704o;
            try {
                int columnIndex = cursorRawQuery.getColumnIndex("word");
                int columnIndex2 = cursorRawQuery.getColumnIndex("language");
                Intrinsics.m151741g(cursorRawQuery);
                NewDBImport$migrateKnownWords$2$1$1 newDBImport$migrateKnownWords$2$1$1 = new NewDBImport$migrateKnownWords$2$1$1(columnIndex2, str, newDBImport, columnIndex, intRef, null);
                this.f107701l = intRef;
                this.f107702m = cursorRawQuery;
                this.f107703n = 1;
                Object objM108741m = ExtensionsKt.m108741m(cursorRawQuery, newDBImport$migrateKnownWords$2$1$1, this);
                if (objM108741m == objF) {
                    return objF;
                }
                closeable = cursorRawQuery;
                obj = objM108741m;
            } catch (Throwable th2) {
                closeable = cursorRawQuery;
                th = th2;
                throw th;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            closeable = (Closeable) this.f107702m;
            intRef = (Ref.IntRef) this.f107701l;
            try {
                ResultKt.m150695b(obj);
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    CloseableKt.m151481a(closeable, th);
                    throw th4;
                }
            }
        }
        CloseableKt.m151481a(closeable, null);
        return "Added known words: " + intRef.f175967b;
    }
}
