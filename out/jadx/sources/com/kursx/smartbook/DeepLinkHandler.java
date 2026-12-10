package com.kursx.smartbook;

import android.content.Intent;
import android.net.Uri;
import androidx.compose.runtime.internal.StabilityInferred;
import com.afollestad.materialdialogs.MaterialDialog;
import com.kursx.smartbook.entities.Region;
import com.kursx.smartbook.home.raffle.ReceiveRaffles;
import com.kursx.smartbook.p211db.dao.BookmarksDao;
import com.kursx.smartbook.p211db.table.Bookmark;
import com.kursx.smartbook.shared.DeepLinkFlow;
import com.kursx.smartbook.shared.DestinationActivity;
import com.kursx.smartbook.shared.DialogBuilder;
import com.kursx.smartbook.shared.RegionManagerImpl;
import com.kursx.smartbook.shared.extensions.KotlinExtensionsKt;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.kursx.smartbook.shared.routing.Router;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.services.core.network.model.HttpRequest;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ \u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0019R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m150671d2 = {"Lcom/kursx/smartbook/DeepLinkHandler;", "", "Lcom/kursx/smartbook/shared/DeepLinkFlow;", "deepLinkFlow", "Lcom/kursx/smartbook/db/dao/BookmarksDao;", "bookmarksDao", "Lcom/kursx/smartbook/shared/routing/Router;", "router", "Lcom/kursx/smartbook/shared/RegionManagerImpl;", "regionManager", "Lcom/kursx/smartbook/home/raffle/ReceiveRaffles;", "receiveRaffles", "<init>", "(Lcom/kursx/smartbook/shared/DeepLinkFlow;Lcom/kursx/smartbook/db/dao/BookmarksDao;Lcom/kursx/smartbook/shared/routing/Router;Lcom/kursx/smartbook/shared/RegionManagerImpl;Lcom/kursx/smartbook/home/raffle/ReceiveRaffles;)V", "Lcom/kursx/smartbook/MainActivity;", "mainActivity", "Landroid/content/Intent;", "intent", "", "c", "(Lcom/kursx/smartbook/MainActivity;Landroid/content/Intent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lcom/kursx/smartbook/shared/DeepLinkFlow;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/db/dao/BookmarksDao;", "Lcom/kursx/smartbook/shared/routing/Router;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/shared/RegionManagerImpl;", "e", "Lcom/kursx/smartbook/home/raffle/ReceiveRaffles;", "app_googleRelease"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class DeepLinkHandler {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final DeepLinkFlow deepLinkFlow;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final BookmarksDao bookmarksDao;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Router router;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final RegionManagerImpl regionManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final ReceiveRaffles receiveRaffles;

    public DeepLinkHandler(DeepLinkFlow deepLinkFlow, BookmarksDao bookmarksDao, Router router, RegionManagerImpl regionManager, ReceiveRaffles receiveRaffles) {
        Intrinsics.m151744j(deepLinkFlow, "deepLinkFlow");
        Intrinsics.m151744j(bookmarksDao, "bookmarksDao");
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(regionManager, "regionManager");
        Intrinsics.m151744j(receiveRaffles, "receiveRaffles");
        this.deepLinkFlow = deepLinkFlow;
        this.bookmarksDao = bookmarksDao;
        this.router = router;
        this.regionManager = regionManager;
        this.receiveRaffles = receiveRaffles;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final CharSequence m99914d(Region region) {
        Intrinsics.m151744j(region, "region");
        return StringExtensionsKt.m108767f(region.getId());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:85:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:87:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:88:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:95:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:97:0x01d1  */
    /* JADX INFO: renamed from: c */
    public final Object m99915c(MainActivity mainActivity, Intent intent, Continuation continuation) {
        DeepLinkHandler$processDeepLink$1 deepLinkHandler$processDeepLink$1;
        Uri data;
        String queryParameter;
        DeepLinkHandler deepLinkHandler;
        String queryParameter2;
        List listE;
        Intent intent2;
        DeepLinkHandler deepLinkHandler2;
        String queryParameter3;
        Bookmark bookmark;
        if (continuation instanceof DeepLinkHandler$processDeepLink$1) {
            deepLinkHandler$processDeepLink$1 = (DeepLinkHandler$processDeepLink$1) continuation;
            int i3 = deepLinkHandler$processDeepLink$1.f105398p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                deepLinkHandler$processDeepLink$1.f105398p = i3 - Integer.MIN_VALUE;
            } else {
                deepLinkHandler$processDeepLink$1 = new DeepLinkHandler$processDeepLink$1(this, continuation);
            }
        } else {
            deepLinkHandler$processDeepLink$1 = new DeepLinkHandler$processDeepLink$1(this, continuation);
        }
        Object objM158288g = deepLinkHandler$processDeepLink$1.f105396n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = deepLinkHandler$processDeepLink$1.f105398p;
        if (i4 == 0) {
            ResultKt.m150695b(objM158288g);
            Uri data2 = intent.getData();
            String scheme = data2 != null ? data2.getScheme() : null;
            if (scheme != null) {
                int iHashCode = scheme.hashCode();
                if (iHashCode != -1852572563) {
                    if (iHashCode == 99617003 && scheme.equals(HttpRequest.DEFAULT_SCHEME)) {
                        String dataString = intent.getDataString();
                        if (KotlinExtensionsKt.m108754i(dataString != null ? Boxing.m151433a(StringsKt.m158007W(dataString, "/raffles?", false, 2, null)) : null)) {
                            Region regionMo101050a = this.regionManager.mo101050a();
                            Region region = Region.Other;
                            if (regionMo101050a == region) {
                                MaterialDialog materialDialogM108236g = DialogBuilder.f117290a.m108236g(mainActivity, mainActivity.getString(com.kursx.smartbook.shared.R.string.f117465A5) + " " + CollectionsKt.m151091E0(CollectionsKt.m151103Q0(Region.m102617b(), region), null, null, null, 0, null, new Function1() { // from class: com.kursx.smartbook.j
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return DeepLinkHandler.m99914d((Region) obj);
                                    }
                                }, 31, null));
                                Intrinsics.m151741g(materialDialogM108236g);
                                materialDialogM108236g.m43406a(false).show();
                                return Unit.f175455a;
                            }
                            Uri data3 = intent.getData();
                            if (data3 == null || (queryParameter3 = data3.getQueryParameter("ids")) == null || (listE = StringsKt.m157995O0(queryParameter3, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) {
                                Uri data4 = intent.getData();
                                if (data4 == null || (queryParameter2 = data4.getQueryParameter("id")) == null) {
                                    return Unit.f175455a;
                                }
                                listE = CollectionsKt.m151033e(queryParameter2);
                            }
                            ReceiveRaffles receiveRaffles = this.receiveRaffles;
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : listE) {
                                if (((String) obj).length() > 0) {
                                    arrayList.add(obj);
                                }
                            }
                            deepLinkHandler$processDeepLink$1.f105394l = this;
                            deepLinkHandler$processDeepLink$1.f105395m = intent;
                            deepLinkHandler$processDeepLink$1.f105398p = 1;
                            if (receiveRaffles.invoke(arrayList, deepLinkHandler$processDeepLink$1) == objF) {
                                return objF;
                            }
                            intent2 = intent;
                            deepLinkHandler2 = this;
                            Router.DefaultImpls.m108934c(deepLinkHandler2.router, DestinationActivity.Main.f117282b, null, false, false, null, 30, null);
                            deepLinkHandler2.deepLinkFlow.m108215c(intent2);
                        } else {
                            this.deepLinkFlow.m108215c(intent);
                        }
                    }
                } else if (scheme.equals("smart-book")) {
                    Uri data5 = intent.getData();
                    String host = data5 != null ? data5.getHost() : null;
                    if (host != null && host.hashCode() == -1524031859 && host.equals("last-bookmark")) {
                        Uri data6 = intent.getData();
                        if (data6 == null || (queryParameter = data6.getLastPathSegment()) == null) {
                            data = intent.getData();
                            if (data != null) {
                                queryParameter = data.getQueryParameter("filename");
                            } else {
                                queryParameter = null;
                            }
                        } else {
                            if (Intrinsics.m151739e(queryParameter, "last-bookmark")) {
                                queryParameter = null;
                            }
                            if (queryParameter == null) {
                                data = intent.getData();
                                if (data != null) {
                                    queryParameter = data.getQueryParameter("filename");
                                } else {
                                    queryParameter = null;
                                }
                            }
                        }
                        CoroutineDispatcher coroutineDispatcherM158454b = Dispatchers.m158454b();
                        DeepLinkHandler$processDeepLink$bookmark$1 deepLinkHandler$processDeepLink$bookmark$1 = new DeepLinkHandler$processDeepLink$bookmark$1(queryParameter, this, null);
                        deepLinkHandler$processDeepLink$1.f105394l = this;
                        deepLinkHandler$processDeepLink$1.f105398p = 2;
                        objM158288g = BuildersKt.m158288g(coroutineDispatcherM158454b, deepLinkHandler$processDeepLink$bookmark$1, deepLinkHandler$processDeepLink$1);
                        if (objM158288g == objF) {
                            return objF;
                        }
                        deepLinkHandler = this;
                        bookmark = (Bookmark) objM158288g;
                        if (bookmark == null) {
                            return Unit.f175455a;
                        }
                        Router.DefaultImpls.m108932a(deepLinkHandler.router, bookmark.getBookFilename(), false, true, bookmark.m101751d(), null, 18, null);
                    }
                }
            }
        } else if (i4 == 1) {
            intent2 = (Intent) deepLinkHandler$processDeepLink$1.f105395m;
            deepLinkHandler2 = (DeepLinkHandler) deepLinkHandler$processDeepLink$1.f105394l;
            ResultKt.m150695b(objM158288g);
            Router.DefaultImpls.m108934c(deepLinkHandler2.router, DestinationActivity.Main.f117282b, null, false, false, null, 30, null);
            deepLinkHandler2.deepLinkFlow.m108215c(intent2);
        } else {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            deepLinkHandler = (DeepLinkHandler) deepLinkHandler$processDeepLink$1.f105394l;
            ResultKt.m150695b(objM158288g);
            bookmark = (Bookmark) objM158288g;
            if (bookmark == null) {
                return Unit.f175455a;
            }
            Router.DefaultImpls.m108932a(deepLinkHandler.router, bookmark.getBookFilename(), false, true, bookmark.m101751d(), null, 18, null);
        }
        return Unit.f175455a;
    }
}
