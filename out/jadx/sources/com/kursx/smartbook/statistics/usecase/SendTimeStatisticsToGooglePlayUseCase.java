package com.kursx.smartbook.statistics.usecase;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.internal.StabilityInferred;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.games.AchievementsClient;
import com.google.android.gms.games.Games;
import com.kursx.smartbook.p211db.repository.ReadingTimeRepository;
import com.kursx.smartbook.statistics.R;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096B¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m150671d2 = {"Lcom/kursx/smartbook/statistics/usecase/SendTimeStatisticsToGooglePlayUseCase;", "Lcom/kursx/smartbook/statistics/usecase/SendTimeStatisticsToGooglePlay;", "Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;", "readingTimeRepository", "<init>", "(Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;)V", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "Lcom/google/android/gms/auth/api/signin/GoogleSignInAccount;", "account", "", "time", "", "f", "(Landroidx/appcompat/app/AppCompatActivity;Lcom/google/android/gms/auth/api/signin/GoogleSignInAccount;J)V", "c", "(Landroidx/appcompat/app/AppCompatActivity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;", "statistics_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class SendTimeStatisticsToGooglePlayUseCase implements SendTimeStatisticsToGooglePlay {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ReadingTimeRepository readingTimeRepository;

    /* JADX INFO: renamed from: com.kursx.smartbook.statistics.usecase.SendTimeStatisticsToGooglePlayUseCase$invoke$1 */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.statistics.usecase.SendTimeStatisticsToGooglePlayUseCase", m151441f = "SendTimeStatisticsToGooglePlay.kt", m151442l = {21}, m151443m = "invoke")
    static final class C157411 extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        Object f118772l;

        /* JADX INFO: renamed from: m */
        Object f118773m;

        /* JADX INFO: renamed from: n */
        Object f118774n;

        /* JADX INFO: renamed from: o */
        /* synthetic */ Object f118775o;

        /* JADX INFO: renamed from: q */
        int f118777q;

        C157411(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f118775o = obj;
            this.f118777q |= Integer.MIN_VALUE;
            return SendTimeStatisticsToGooglePlayUseCase.this.invoke(null, this);
        }
    }

    public SendTimeStatisticsToGooglePlayUseCase(ReadingTimeRepository readingTimeRepository) {
        Intrinsics.m151744j(readingTimeRepository, "readingTimeRepository");
        this.readingTimeRepository = readingTimeRepository;
    }

    /* JADX INFO: renamed from: f */
    private final void m109237f(AppCompatActivity activity, GoogleSignInAccount account, long time) {
        AchievementsClient achievementsClient = Games.getAchievementsClient((Activity) activity, account);
        Intrinsics.m151743i(achievementsClient, "getAchievementsClient(...)");
        if (time > 1800000000) {
            achievementsClient.unlock(activity.getString(R.string.f118597g));
        }
        if (time > 720000000) {
            achievementsClient.unlock(activity.getString(R.string.f118592b));
        }
        if (time > 360000000) {
            achievementsClient.unlock(activity.getString(R.string.f118600j));
        }
        if (time > 180000000) {
            achievementsClient.unlock(activity.getString(R.string.f118596f));
        }
        if (time > 90000000) {
            achievementsClient.unlock(activity.getString(R.string.f118593c));
        }
        if (time > 36000000) {
            achievementsClient.unlock(activity.getString(R.string.f118599i));
        }
        if (time > 18000000) {
            achievementsClient.unlock(activity.getString(R.string.f118595e));
        }
        if (time > 3600000) {
            achievementsClient.unlock(activity.getString(R.string.f118598h));
        }
        if (time > 1800000) {
            achievementsClient.unlock(activity.getString(R.string.f118594d));
        }
        if (time > TTAdConstant.AD_MAX_EVENT_TIME) {
            achievementsClient.unlock(activity.getString(R.string.f118591a));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Object invoke(AppCompatActivity appCompatActivity, Continuation continuation) {
        C157411 c157411;
        GoogleSignInAccount lastSignedInAccount;
        Object objM158288g;
        SendTimeStatisticsToGooglePlayUseCase sendTimeStatisticsToGooglePlayUseCase;
        if (continuation instanceof C157411) {
            c157411 = (C157411) continuation;
            int i3 = c157411.f118777q;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c157411.f118777q = i3 - Integer.MIN_VALUE;
            } else {
                c157411 = new C157411(continuation);
            }
        } else {
            c157411 = new C157411(continuation);
        }
        Object obj = c157411.f118775o;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c157411.f118777q;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            lastSignedInAccount = GoogleSignIn.getLastSignedInAccount(appCompatActivity);
            if (lastSignedInAccount == null) {
                return Unit.f175455a;
            }
            CoroutineDispatcher coroutineDispatcherM158454b = Dispatchers.m158454b();
            SendTimeStatisticsToGooglePlayUseCase$invoke$seconds$1 sendTimeStatisticsToGooglePlayUseCase$invoke$seconds$1 = new SendTimeStatisticsToGooglePlayUseCase$invoke$seconds$1(this, null);
            c157411.f118772l = this;
            c157411.f118773m = appCompatActivity;
            c157411.f118774n = lastSignedInAccount;
            c157411.f118777q = 1;
            objM158288g = BuildersKt.m158288g(coroutineDispatcherM158454b, sendTimeStatisticsToGooglePlayUseCase$invoke$seconds$1, c157411);
            if (objM158288g == objF) {
                return objF;
            }
            sendTimeStatisticsToGooglePlayUseCase = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) c157411.f118774n;
            AppCompatActivity appCompatActivity2 = (AppCompatActivity) c157411.f118773m;
            SendTimeStatisticsToGooglePlayUseCase sendTimeStatisticsToGooglePlayUseCase2 = (SendTimeStatisticsToGooglePlayUseCase) c157411.f118772l;
            ResultKt.m150695b(obj);
            lastSignedInAccount = googleSignInAccount;
            appCompatActivity = appCompatActivity2;
            sendTimeStatisticsToGooglePlayUseCase = sendTimeStatisticsToGooglePlayUseCase2;
            objM158288g = obj;
        }
        int iIntValue = ((Number) objM158288g).intValue();
        if (iIntValue > 600) {
            long j3 = ((long) iIntValue) * 1000;
            Games.getLeaderboardsClient((Activity) appCompatActivity, lastSignedInAccount).submitScore(appCompatActivity.getString(R.string.f118601k), j3);
            sendTimeStatisticsToGooglePlayUseCase.m109237f(appCompatActivity, lastSignedInAccount, j3);
        }
        return Unit.f175455a;
    }
}
