package com.yandex.div.core.view2.items;

import android.net.Uri;
import android.view.View;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.yandex.div.core.DivViewFacade;
import com.yandex.div.core.view2.divs.widgets.DivPagerView;
import com.yandex.div.core.view2.divs.widgets.DivRecyclerView;
import com.yandex.div.core.view2.divs.widgets.DivTabsLayout;
import com.yandex.div.internal.Assert;
import com.yandex.div.internal.KAssert;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.DivGallery;
import com.yandex.div2.DivSizeUnit;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0013J\u001f\u0010\u0018\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0018\u0010\u0013J\u0017\u0010\u0019\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u001d\u0010\u001e\u001a\u00020\u001c*\u00020\t2\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, m150671d2 = {"Lcom/yandex/div/core/view2/items/DivItemChangeActionHandler;", "", "<init>", "()V", "", "authority", "", "a", "(Ljava/lang/String;)Z", "Landroid/net/Uri;", "uri", "Lcom/yandex/div/core/DivViewFacade;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/net/Uri;Lcom/yandex/div/core/DivViewFacade;Lcom/yandex/div/json/expressions/ExpressionResolver;)Z", "Lcom/yandex/div/core/view2/items/DivViewWithItems;", "l", "(Landroid/net/Uri;Lcom/yandex/div/core/view2/items/DivViewWithItems;)Z", "e", "f", "h", "g", "i", "j", "(Lcom/yandex/div/core/view2/items/DivViewWithItems;)Z", CampaignEx.JSON_KEY_AD_K, "", "default", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/net/Uri;I)I", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class DivItemChangeActionHandler {

    /* JADX INFO: renamed from: a */
    public static final DivItemChangeActionHandler f134090a = new DivItemChangeActionHandler();

    private DivItemChangeActionHandler() {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:30:0x0052 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: a */
    public static final boolean m122434a(String authority) {
        if (authority != null) {
            switch (authority.hashCode()) {
                case -1789088446:
                    if (authority.equals("set_next_item")) {
                        return true;
                    }
                    break;
                case -1509135083:
                    if (authority.equals("scroll_backward")) {
                        return true;
                    }
                    break;
                case -1348467885:
                    if (authority.equals("scroll_forward")) {
                        return true;
                    }
                    break;
                case -1280379330:
                    if (authority.equals("set_previous_item")) {
                        return true;
                    }
                    break;
                case -770388272:
                    if (authority.equals("scroll_to_start")) {
                        return true;
                    }
                    break;
                case -88123690:
                    if (authority.equals("set_current_item")) {
                        return true;
                    }
                    break;
                case 633820873:
                    if (authority.equals("scroll_to_end")) {
                        return true;
                    }
                    break;
                case 1099321339:
                    if (authority.equals("scroll_to_position")) {
                        return true;
                    }
                    break;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    private final int m122435b(Uri uri, int i3) {
        String queryParameter = uri.getQueryParameter("step");
        if (queryParameter == null) {
            return i3;
        }
        try {
            return Integer.parseInt(queryParameter);
        } catch (NumberFormatException unused) {
            KAssert kAssert = KAssert.f135472a;
            if (!Assert.m123228q()) {
                return i3;
            }
            Assert.m123222k(queryParameter + " is not a number");
            return i3;
        }
    }

    /* JADX INFO: renamed from: c */
    static /* synthetic */ int m122436c(DivItemChangeActionHandler divItemChangeActionHandler, Uri uri, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i3 = 1;
        }
        return divItemChangeActionHandler.m122435b(uri, i3);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: d */
    public static final boolean m122437d(Uri uri, DivViewFacade view, ExpressionResolver resolver) {
        Intrinsics.m151744j(uri, "uri");
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(resolver, "resolver");
        String queryParameter = uri.getQueryParameter("id");
        if (queryParameter == null) {
            KAssert kAssert = KAssert.f135472a;
            if (Assert.m123228q()) {
                Assert.m123222k("id param is required to set item");
            }
            return false;
        }
        View viewFindViewWithTag = view.getView().findViewWithTag(queryParameter);
        if (viewFindViewWithTag == null) {
            return false;
        }
        String authority = uri.getAuthority();
        DivViewWithItems divViewWithItemsM122460a = DivViewWithItems.INSTANCE.m122460a();
        if (divViewWithItemsM122460a == null) {
            if (viewFindViewWithTag instanceof DivRecyclerView) {
                DivRecyclerView divRecyclerView = (DivRecyclerView) viewFindViewWithTag;
                DivGallery div = divRecyclerView.getDiv();
                Intrinsics.m151741g(div);
                int i3 = DivViewWithItems.Companion.WhenMappings.f134095a[((DivGallery.ScrollMode) div.scrollMode.mo124184c(resolver)).ordinal()];
                if (i3 == 1) {
                    divViewWithItemsM122460a = new DivViewWithItems.Gallery(divRecyclerView, DivItemChangeActionHandlerKt.m122448c(authority));
                } else {
                    if (i3 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    divViewWithItemsM122460a = new DivViewWithItems.PagingGallery(divRecyclerView, DivItemChangeActionHandlerKt.m122448c(authority));
                }
            } else if (viewFindViewWithTag instanceof DivPagerView) {
                divViewWithItemsM122460a = new DivViewWithItems.Pager((DivPagerView) viewFindViewWithTag);
            } else {
                divViewWithItemsM122460a = viewFindViewWithTag instanceof DivTabsLayout ? new DivViewWithItems.Tabs((DivTabsLayout) viewFindViewWithTag) : null;
            }
        }
        if (divViewWithItemsM122460a == null || authority == null) {
            return false;
        }
        switch (authority.hashCode()) {
            case -1789088446:
                if (authority.equals("set_next_item")) {
                    return f134090a.m122438e(uri, divViewWithItemsM122460a);
                }
                return false;
            case -1509135083:
                if (authority.equals("scroll_backward")) {
                    return f134090a.m122440g(uri, divViewWithItemsM122460a);
                }
                return false;
            case -1348467885:
                if (authority.equals("scroll_forward")) {
                    return f134090a.m122441h(uri, divViewWithItemsM122460a);
                }
                return false;
            case -1280379330:
                if (authority.equals("set_previous_item")) {
                    return f134090a.m122439f(uri, divViewWithItemsM122460a);
                }
                return false;
            case -770388272:
                if (authority.equals("scroll_to_start")) {
                    return f134090a.m122444k(divViewWithItemsM122460a);
                }
                return false;
            case -88123690:
                if (authority.equals("set_current_item")) {
                    return f134090a.m122445l(uri, divViewWithItemsM122460a);
                }
                return false;
            case 633820873:
                if (authority.equals("scroll_to_end")) {
                    return f134090a.m122443j(divViewWithItemsM122460a);
                }
                return false;
            case 1099321339:
                if (authority.equals("scroll_to_position")) {
                    return f134090a.m122442i(uri, divViewWithItemsM122460a);
                }
                return false;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: e */
    private final boolean m122438e(Uri uri, DivViewWithItems view) {
        view.mo122459j(DivItemChangeActionHandlerKt.m122449d(uri, view.mo122452b(), view.mo122453c(), view.getScrollRange(), view.getScrollOffset(), view.getMetrics()).mo122478b(m122436c(this, uri, 0, 1, null)));
        return true;
    }

    /* JADX INFO: renamed from: f */
    private final boolean m122439f(Uri uri, DivViewWithItems view) {
        view.mo122459j(DivItemChangeActionHandlerKt.m122449d(uri, view.mo122452b(), view.mo122453c(), view.getScrollRange(), view.getScrollOffset(), view.getMetrics()).mo122480d(m122436c(this, uri, 0, 1, null)));
        return true;
    }

    /* JADX INFO: renamed from: g */
    private final boolean m122440g(Uri uri, DivViewWithItems view) {
        DivViewWithItems.m122451h(view, DivItemChangeActionHandlerKt.m122449d(uri, view.mo122452b(), view.mo122453c(), view.getScrollRange(), view.getScrollOffset(), view.getMetrics()).mo122479c(-m122436c(this, uri, 0, 1, null)), null, 2, null);
        return true;
    }

    /* JADX INFO: renamed from: h */
    private final boolean m122441h(Uri uri, DivViewWithItems view) {
        DivViewWithItems.m122451h(view, DivItemChangeActionHandlerKt.m122449d(uri, view.mo122452b(), view.mo122453c(), view.getScrollRange(), view.getScrollOffset(), view.getMetrics()).mo122479c(m122436c(this, uri, 0, 1, null)), null, 2, null);
        return true;
    }

    /* JADX INFO: renamed from: i */
    private final boolean m122442i(Uri uri, DivViewWithItems view) {
        DivItemChangeActionHandlerKt.m122449d(uri, view.mo122452b(), view.mo122453c(), view.getScrollRange(), view.getScrollOffset(), view.getMetrics());
        view.mo122457g(m122436c(this, uri, 0, 1, null), DivSizeUnit.DP);
        return true;
    }

    /* JADX INFO: renamed from: j */
    private final boolean m122443j(DivViewWithItems view) {
        view.mo122458i();
        return true;
    }

    /* JADX INFO: renamed from: k */
    private final boolean m122444k(DivViewWithItems view) {
        view.mo122459j(0);
        return true;
    }

    /* JADX INFO: renamed from: l */
    private final boolean m122445l(Uri uri, DivViewWithItems view) {
        String queryParameter = uri.getQueryParameter("item");
        if (queryParameter == null) {
            KAssert kAssert = KAssert.f135472a;
            if (Assert.m123228q()) {
                Assert.m123222k("item is required to set current item");
            }
            return false;
        }
        try {
            view.mo122459j(Integer.parseInt(queryParameter));
            return true;
        } catch (NumberFormatException unused) {
            KAssert kAssert2 = KAssert.f135472a;
            if (!Assert.m123228q()) {
                return false;
            }
            Assert.m123222k(queryParameter + " is not a number");
            return false;
        }
    }
}
