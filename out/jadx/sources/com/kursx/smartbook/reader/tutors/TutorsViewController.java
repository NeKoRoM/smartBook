package com.kursx.smartbook.reader.tutors;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.p504lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.smartbook.ads.R;
import com.kursx.smartbook.ads.banner.BannerAds;
import com.kursx.smartbook.common.RemoteConfig;
import com.kursx.smartbook.p211db.repository.RecommendationsRepository;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.reader.ReaderActivity;
import com.kursx.smartbook.reader.controllers.ReaderViewController;
import com.kursx.smartbook.reader.layout.manager.PagesLayoutManager;
import com.kursx.smartbook.shared.extensions.ActivityExtensionsKt;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\r\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u000eJ\u000f\u0010\u0012\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0012\u0010\u000eJ\u000f\u0010\u0013\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R<\u0010!\u001a*\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001b0\u001aj\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001b`\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010$\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010#R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010-\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010+R\u0016\u00100\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00101\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000f\u0010/R\u0016\u00103\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u0010/R\u0016\u00105\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u0010/R\"\u00109\u001a\u00020\u001d8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b6\u0010/\u001a\u0004\b&\u00107\"\u0004\b*\u00108¨\u0006:"}, m150671d2 = {"Lcom/kursx/smartbook/reader/tutors/TutorsViewController;", "Lcom/kursx/smartbook/reader/tutors/TutorialListener;", "Lcom/kursx/smartbook/reader/ReaderActivity;", "readerActivity", "Lcom/kursx/smartbook/prefs/Preferences;", "preferences", "Lcom/kursx/smartbook/common/RemoteConfig;", "remoteConfig", "Lcom/kursx/smartbook/db/repository/RecommendationsRepository;", "recommendationsRepository", "<init>", "(Lcom/kursx/smartbook/reader/ReaderActivity;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/common/RemoteConfig;Lcom/kursx/smartbook/db/repository/RecommendationsRepository;)V", "", "f", "()V", CampaignEx.JSON_KEY_AD_K, "i", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "a", "onComplete", "Lcom/kursx/smartbook/reader/ReaderActivity;", "Lcom/kursx/smartbook/prefs/Preferences;", "c", "Lcom/kursx/smartbook/common/RemoteConfig;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/db/repository/RecommendationsRepository;", "Ljava/util/ArrayList;", "Lkotlin/Pair;", "", "Landroid/view/View;", "Lkotlin/collections/ArrayList;", "e", "Ljava/util/ArrayList;", "tutorials", "", "I", C14170v8.h.f104147L, "Lcom/kursx/smartbook/reader/tutors/TutorsFragment;", "g", "Lcom/kursx/smartbook/reader/tutors/TutorsFragment;", "tutorsFragment", "Landroid/widget/TextView;", "h", "Landroid/widget/TextView;", "en", "ru", "j", "Landroid/view/View;", "addWord", "leftButton", "l", "readerTranslate", "m", "translateLayout", C13832nb.f102296q, "()Landroid/view/View;", "(Landroid/view/View;)V", "paragraphHolder", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TutorsViewController implements TutorialListener {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ReaderActivity readerActivity;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Preferences preferences;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final RemoteConfig remoteConfig;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final RecommendationsRepository recommendationsRepository;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final ArrayList tutorials;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int position;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private TutorsFragment tutorsFragment;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private TextView en;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private TextView ru;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private View addWord;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private View leftButton;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private View readerTranslate;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private View translateLayout;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public View paragraphHolder;

    public TutorsViewController(ReaderActivity readerActivity, Preferences preferences, RemoteConfig remoteConfig, RecommendationsRepository recommendationsRepository) {
        Intrinsics.m151744j(readerActivity, "readerActivity");
        Intrinsics.m151744j(preferences, "preferences");
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(recommendationsRepository, "recommendationsRepository");
        this.readerActivity = readerActivity;
        this.preferences = preferences;
        this.remoteConfig = remoteConfig;
        this.recommendationsRepository = recommendationsRepository;
        this.tutorials = new ArrayList();
    }

    /* JADX INFO: renamed from: f */
    private final void m105926f() {
        ReaderActivity readerActivity = this.readerActivity;
        BannerAds bannerAdsM105101U0 = readerActivity.m105101U0();
        View viewFindViewById = readerActivity.findViewById(R.id.f105692a);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        BannerAds.m100091e(bannerAdsM105101U0, (FrameLayout) viewFindViewById, false, 2, null);
        this.readerActivity.m105118o1();
        ReaderViewController viewController = this.readerActivity.getViewController();
        if (viewController != null) {
            viewController.m105327F0(true);
            viewController.m105329I0();
        }
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this.readerActivity), null, null, new TutorsViewController$closeDemo$3(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final Unit m105927j(TutorsViewController tutorsViewController) {
        tutorsViewController.preferences.m104932D(SBKey.READER_HINT.f112652c, true);
        tutorsViewController.m105928k();
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: k */
    private final void m105928k() {
        int i3 = this.position;
        TutorsFragment tutorsFragment = null;
        if (i3 == 1) {
            View view = this.translateLayout;
            if (view == null) {
                Intrinsics.m151734B("translateLayout");
                view = null;
            }
            view.performClick();
        } else if (i3 == 2) {
            AppCompatImageView appCompatImageView = (AppCompatImageView) m105929g().findViewById(com.kursx.smartbook.reader.R.id.f112800J);
            Intrinsics.m151741g(appCompatImageView);
            ViewExtensionsKt.m108773F(appCompatImageView, Integer.valueOf(com.kursx.smartbook.res.R.drawable.f114231L));
            appCompatImageView.invalidate();
        }
        Pair pair = (Pair) CollectionsKt.m151154x0(this.tutorials, this.position);
        if (pair == null) {
            onComplete();
            return;
        }
        String str = (String) pair.getFirst();
        View view2 = (View) pair.getSecond();
        TutorsFragment tutorsFragment2 = this.tutorsFragment;
        if (tutorsFragment2 == null) {
            Intrinsics.m151734B("tutorsFragment");
            tutorsFragment2 = null;
        }
        tutorsFragment2.m105917c0(this.position);
        TutorsFragment tutorsFragment3 = this.tutorsFragment;
        if (tutorsFragment3 == null) {
            Intrinsics.m151734B("tutorsFragment");
        } else {
            tutorsFragment = tutorsFragment3;
        }
        tutorsFragment.m105920k0(view2, str, this.position >= this.tutorials.size());
    }

    @Override // com.kursx.smartbook.reader.tutors.TutorialListener
    /* JADX INFO: renamed from: a */
    public void mo105902a() {
        this.position++;
        m105928k();
    }

    @Override // com.kursx.smartbook.reader.tutors.TutorialListener
    /* JADX INFO: renamed from: b */
    public void mo105903b() {
        this.position--;
        m105928k();
    }

    /* JADX INFO: renamed from: g */
    public final View m105929g() {
        View view = this.paragraphHolder;
        if (view != null) {
            return view;
        }
        Intrinsics.m151734B("paragraphHolder");
        return null;
    }

    /* JADX INFO: renamed from: h */
    public final void m105930h(View view) {
        Intrinsics.m151744j(view, "<set-?>");
        this.paragraphHolder = view;
    }

    /* JADX INFO: renamed from: i */
    public final void m105931i() {
        View childAt;
        Object objM150685b;
        PagesLayoutManager.Column columnM105606Q;
        ArrayList views;
        TextView textView;
        TutorsFragment tutorsFragmentM105921a = TutorsFragment.INSTANCE.m105921a(this.tutorials.size());
        this.tutorsFragment = tutorsFragmentM105921a;
        TutorsFragment tutorsFragment = null;
        if (tutorsFragmentM105921a == null) {
            Intrinsics.m151734B("tutorsFragment");
            tutorsFragmentM105921a = null;
        }
        tutorsFragmentM105921a.m105919j0(this);
        TutorsFragment tutorsFragment2 = this.tutorsFragment;
        if (tutorsFragment2 == null) {
            Intrinsics.m151734B("tutorsFragment");
            tutorsFragment2 = null;
        }
        tutorsFragment2.m105918i0(new Function0() { // from class: com.kursx.smartbook.reader.tutors.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TutorsViewController.m105927j(this.f114171b);
            }
        });
        RecyclerView recyclerView = (RecyclerView) this.readerActivity.findViewById(com.kursx.smartbook.reader.R.id.f112816Z);
        int i3 = 0;
        while (true) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            if (linearLayoutManager == null || (childAt = linearLayoutManager.getChildAt(linearLayoutManager.findFirstCompletelyVisibleItemPosition() + i3)) == null) {
                RecyclerView.LayoutManager layoutManager2 = recyclerView.getLayoutManager();
                PagesLayoutManager pagesLayoutManager = layoutManager2 instanceof PagesLayoutManager ? (PagesLayoutManager) layoutManager2 : null;
                childAt = (pagesLayoutManager == null || (columnM105606Q = pagesLayoutManager.m105606Q()) == null || (views = columnM105606Q.getViews()) == null) ? null : (View) CollectionsKt.m151152w0(views);
                if (childAt == null) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        RecyclerView.LayoutManager layoutManager3 = recyclerView.getLayoutManager();
                        objM150685b = Result.m150685b(layoutManager3 != null ? layoutManager3.getChildAt(i3) : null);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM150685b = Result.m150685b(ResultKt.m150694a(th));
                    }
                    if (Result.m150690g(objM150685b)) {
                        objM150685b = null;
                    }
                    childAt = (View) objM150685b;
                    if (childAt == null) {
                        return;
                    }
                }
            }
            m105930h(childAt);
            i3++;
            if (m105929g().getY() >= 0.0f && (textView = (TextView) m105929g().findViewById(com.kursx.smartbook.reader.R.id.f112793C)) != null) {
                this.en = textView;
                this.ru = (TextView) m105929g().findViewById(com.kursx.smartbook.reader.R.id.f112797G);
                this.addWord = this.readerActivity.findViewById(com.kursx.smartbook.reader.R.id.f112807Q);
                this.leftButton = this.readerActivity.findViewById(com.kursx.smartbook.translation.R.id.f119754G0);
                this.readerTranslate = this.readerActivity.findViewById(com.kursx.smartbook.reader.R.id.f112826e0);
                this.translateLayout = this.readerActivity.findViewById(com.kursx.smartbook.reader.R.id.f112801K);
                View viewFindViewById = this.readerActivity.findViewById(R.id.f105692a);
                viewFindViewById.getLayoutParams().height = 0;
                viewFindViewById.requestLayout();
                this.readerActivity.m105097E1();
                View view = this.readerTranslate;
                if (view == null) {
                    Intrinsics.m151734B("readerTranslate");
                    view = null;
                }
                ViewExtensionsKt.m108797r(view);
                ViewExtensionsKt.m108795p(ActivityExtensionsKt.m108698e(this.readerActivity, com.kursx.smartbook.reader.R.id.f112809S));
                ArrayList arrayList = this.tutorials;
                String string = this.readerActivity.getString(com.kursx.smartbook.shared.R.string.f117503E7);
                TextView textView2 = this.en;
                if (textView2 == null) {
                    Intrinsics.m151734B("en");
                    textView2 = null;
                }
                arrayList.add(TuplesKt.m150704a(string, textView2));
                ArrayList arrayList2 = this.tutorials;
                String string2 = this.readerActivity.getString(com.kursx.smartbook.shared.R.string.f117512F7);
                View view2 = this.addWord;
                if (view2 == null) {
                    Intrinsics.m151734B("addWord");
                    view2 = null;
                }
                arrayList2.add(TuplesKt.m150704a(string2, view2));
                ArrayList arrayList3 = this.tutorials;
                String string3 = this.readerActivity.getString(com.kursx.smartbook.shared.R.string.f117521G7);
                View view3 = this.translateLayout;
                if (view3 == null) {
                    Intrinsics.m151734B("translateLayout");
                    view3 = null;
                }
                arrayList3.add(TuplesKt.m150704a(string3, view3));
                ArrayList arrayList4 = this.tutorials;
                String string4 = this.readerActivity.getString(com.kursx.smartbook.shared.R.string.f117530H7);
                View view4 = this.readerTranslate;
                if (view4 == null) {
                    Intrinsics.m151734B("readerTranslate");
                    view4 = null;
                }
                arrayList4.add(TuplesKt.m150704a(string4, view4));
                FragmentManager supportFragmentManager = this.readerActivity.getSupportFragmentManager();
                Intrinsics.m151743i(supportFragmentManager, "getSupportFragmentManager(...)");
                FragmentTransaction fragmentTransactionM31024q = supportFragmentManager.m31024q();
                Intrinsics.m151743i(fragmentTransactionM31024q, "beginTransaction()");
                int i4 = com.kursx.smartbook.reader.R.id.f112847s;
                TutorsFragment tutorsFragment3 = this.tutorsFragment;
                if (tutorsFragment3 == null) {
                    Intrinsics.m151734B("tutorsFragment");
                } else {
                    tutorsFragment = tutorsFragment3;
                }
                fragmentTransactionM31024q.m31132b(i4, tutorsFragment);
                fragmentTransactionM31024q.mo30758j();
                return;
            }
        }
    }

    @Override // com.kursx.smartbook.reader.tutors.TutorialListener
    public void onComplete() {
        TutorsFragment tutorsFragment = this.tutorsFragment;
        if (tutorsFragment == null) {
            Intrinsics.m151734B("tutorsFragment");
            tutorsFragment = null;
        }
        tutorsFragment.m105916a0();
        m105926f();
    }
}
