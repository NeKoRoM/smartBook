package com.kursx.smartbook.load.p217sb;

import com.kursx.smartbook.load.LoadActivity;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.server.exception.IOExtensionsKt;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.R;
import com.kursx.smartbook.shared.model.C15665SB;
import java.io.File;
import java.io.IOException;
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
import net.lingala.zip4j.exception.ZipException;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\n"}, m150671d2 = {"<anonymous>", "", "it", "Lkotlin/Function1;", "", ""}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.load.sb.SBLoader$initView$1$1", m151441f = "SBLoader.kt", m151442l = {}, m151443m = "invokeSuspend")
final class SBLoader$initView$1$1 extends SuspendLambda implements Function2<Function1<? super Integer, ? extends Unit>, Continuation<? super String>, Object> {

    /* JADX INFO: renamed from: l */
    int f111203l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ C15665SB f111204m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ SBLoader f111205n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ File f111206o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Ref.ObjectRef f111207p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ LoadActivity f111208q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SBLoader$initView$1$1(C15665SB c15665sb, SBLoader sBLoader, File file, Ref.ObjectRef objectRef, LoadActivity loadActivity, Continuation continuation) {
        super(2, continuation);
        this.f111204m = c15665sb;
        this.f111205n = sBLoader;
        this.f111206o = file;
        this.f111207p = objectRef;
        this.f111208q = loadActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SBLoader$initView$1$1(this.f111204m, this.f111205n, this.f111206o, this.f111207p, this.f111208q, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(Function1 function1, Continuation continuation) {
        return ((SBLoader$initView$1$1) create(function1, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BookEntity bookEntityMo106075c;
        IntrinsicsKt.m151432f();
        if (this.f111203l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        try {
            if (this.f111204m.getHash().length() > 0 && (bookEntityMo106075c = this.f111205n.getCom.ironsource.zk.a java.lang.String().mo106075c(this.f111204m.getHash())) != null && bookEntityMo106075c.getIsPaid()) {
                this.f111204m.m108879u(true);
            }
            if (!this.f111206o.exists()) {
                return this.f111208q.getString(R.string.f117685Z0);
            }
            Ref.ObjectRef objectRef = this.f111207p;
            SBLoader sBLoader = this.f111205n;
            C15665SB c15665sb = this.f111204m;
            LoadActivity loadActivity = this.f111208q;
            objectRef.f175969b = sBLoader.mo104073p(c15665sb, loadActivity, this.f111206o, loadActivity.m103976J0().getBooksDao(), this.f111205n.getBookStatisticsRepository());
            return null;
        } catch (IOException e3) {
            return IOExtensionsKt.m106298u(e3, this.f111205n.getStringResource(), this.f111205n.getNetworkManager(), this.f111205n.getRemoteConfig());
        } catch (ZipException unused) {
            return this.f111208q.getString(R.string.f117635T4);
        } catch (Exception e4) {
            LoggerKt.m108356c(new Exception("SBLoader" + this.f111204m.getFilename(), e4), null, 2, null);
            return this.f111208q.getString(R.string.f117566L7);
        }
    }
}
