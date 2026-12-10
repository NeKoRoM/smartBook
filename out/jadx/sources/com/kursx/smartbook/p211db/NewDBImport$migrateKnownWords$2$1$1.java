package com.kursx.smartbook.p211db;

import android.database.Cursor;
import android.database.sqlite.SQLiteConstraintException;
import com.kursx.smartbook.database.repository.KnownWordsRepository;
import com.kursx.smartbook.entities.Direction;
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
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Landroid/database/Cursor;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.db.NewDBImport$migrateKnownWords$2$1$1", m151441f = "NewDBImport.kt", m151442l = {119}, m151443m = "invokeSuspend")
final class NewDBImport$migrateKnownWords$2$1$1 extends SuspendLambda implements Function2<Cursor, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f107706l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f107707m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ int f107708n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f107709o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ NewDBImport f107710p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ int f107711q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ Ref.IntRef f107712r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NewDBImport$migrateKnownWords$2$1$1(int i3, String str, NewDBImport newDBImport, int i4, Ref.IntRef intRef, Continuation continuation) {
        super(2, continuation);
        this.f107708n = i3;
        this.f107709o = str;
        this.f107710p = newDBImport;
        this.f107711q = i4;
        this.f107712r = intRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        NewDBImport$migrateKnownWords$2$1$1 newDBImport$migrateKnownWords$2$1$1 = new NewDBImport$migrateKnownWords$2$1$1(this.f107708n, this.f107709o, this.f107710p, this.f107711q, this.f107712r, continuation);
        newDBImport$migrateKnownWords$2$1$1.f107707m = obj;
        return newDBImport$migrateKnownWords$2$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(Cursor cursor, Continuation continuation) {
        return ((NewDBImport$migrateKnownWords$2$1$1) create(cursor, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f107706l;
        try {
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                Cursor cursor = (Cursor) this.f107707m;
                String string = cursor.getString(this.f107708n);
                Intrinsics.m151741g(string);
                Direction direction = StringsKt.m158007W(string, "-", false, 2, null) ? new Direction(string) : new Direction(string, this.f107709o);
                KnownWordsRepository knownWordsRepository = this.f107710p.knownWordsRepository;
                String string2 = cursor.getString(this.f107711q);
                Intrinsics.m151743i(string2, "getString(...)");
                this.f107706l = 1;
                obj = knownWordsRepository.mo101301m(string2, direction, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                this.f107712r.f175967b++;
            }
        } catch (SQLiteConstraintException e3) {
            e3.printStackTrace();
        }
        return Unit.f175455a;
    }
}
