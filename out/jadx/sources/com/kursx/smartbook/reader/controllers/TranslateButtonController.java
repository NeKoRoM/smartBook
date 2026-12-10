package com.kursx.smartbook.reader.controllers;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.os.Build;
import android.view.ActionMode;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.kursx.smartbook.common.StringUtil;
import com.kursx.smartbook.entities.TextTranslator;
import com.kursx.smartbook.entities.Translator;
import com.kursx.smartbook.prefs.KeyValue;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.reader.holder.ParagraphHolder;
import com.kursx.smartbook.reader.layout.manager.PagesLayoutManager;
import com.kursx.smartbook.reader.layout.manager.ScrollLayoutManager;
import com.kursx.smartbook.reader.span.ReaderSpanKt;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.DisplayManager;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.R;
import com.kursx.smartbook.shared.ReaderText;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.translation.TranslationLayout;
import com.kursx.smartbook.translation.TranslatorExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00122\b\b\u0002\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\u00122\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0012¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010%\u001a\u0004\b&\u0010'R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010(R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010+R$\u00102\u001a\u0004\u0018\u00010,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b)\u00101R$\u00107\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b#\u00105\"\u0004\b6\u0010\u001cR\u0017\u0010=\u001a\u0002088\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\"\u0010E\u001a\u00020>8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010D¨\u0006F"}, m150671d2 = {"Lcom/kursx/smartbook/reader/controllers/TranslateButtonController;", "Landroid/view/View$OnClickListener;", "Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;", "translateButton", "Landroidx/recyclerview/widget/RecyclerView;", "pager", "Lcom/kursx/smartbook/translation/TranslationLayout;", "translationLayout", "Lcom/kursx/smartbook/shared/preferences/Colors;", "colors", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "encrData", "<init>", "(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;Landroidx/recyclerview/widget/RecyclerView;Lcom/kursx/smartbook/translation/TranslationLayout;Lcom/kursx/smartbook/shared/preferences/Colors;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/shared/EncrDataImpl;)V", "Landroid/view/View;", "v", "", "onClick", "(Landroid/view/View;)V", "", "phrase", "a", "(Z)V", "Lcom/kursx/smartbook/shared/ReaderText;", "readerText", "h", "(Lcom/kursx/smartbook/shared/ReaderText;)V", "f", "()V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;", "c", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/kursx/smartbook/translation/TranslationLayout;", "e", "()Lcom/kursx/smartbook/translation/TranslationLayout;", "Lcom/kursx/smartbook/shared/preferences/Colors;", "g", "Lcom/kursx/smartbook/prefs/Preferences;", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "Landroid/view/ActionMode;", "i", "Landroid/view/ActionMode;", "getActionMode", "()Landroid/view/ActionMode;", "(Landroid/view/ActionMode;)V", "actionMode", "j", "Lcom/kursx/smartbook/shared/ReaderText;", "()Lcom/kursx/smartbook/shared/ReaderText;", "setSelectedReaderText", "selectedReaderText", "Landroid/view/ActionMode$Callback;", CampaignEx.JSON_KEY_AD_K, "Landroid/view/ActionMode$Callback;", "getCallback", "()Landroid/view/ActionMode$Callback;", "callback", "", "l", "I", "getLastLogo", "()I", "setLastLogo", "(I)V", "lastLogo", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TranslateButtonController implements View.OnClickListener {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ExtendedFloatingActionButton translateButton;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final RecyclerView pager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final TranslationLayout translationLayout;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Colors colors;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final EncrDataImpl encrData;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private ActionMode actionMode;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private ReaderText selectedReaderText;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final ActionMode.Callback callback;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private int lastLogo;

    public TranslateButtonController(ExtendedFloatingActionButton translateButton, RecyclerView pager, TranslationLayout translationLayout, Colors colors, Preferences prefs, EncrDataImpl encrData) {
        int iM108902g;
        Intrinsics.m151744j(translateButton, "translateButton");
        Intrinsics.m151744j(pager, "pager");
        Intrinsics.m151744j(translationLayout, "translationLayout");
        Intrinsics.m151744j(colors, "colors");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(encrData, "encrData");
        this.translateButton = translateButton;
        this.pager = pager;
        this.translationLayout = translationLayout;
        this.colors = colors;
        this.prefs = prefs;
        this.encrData = encrData;
        this.callback = Build.VERSION.SDK_INT >= 23 ? new ActionModeCallback2(this) : new ActionModeCallback(this);
        m105407b(this, false, 1, null);
        if (DateTime.f117260a.m108209j(prefs) || !prefs.m104950k(SBKey.DOUBLE_CLICK.f112593c, false)) {
            translateButton.setText(R.string.f117840p7);
            translateButton.getLayoutParams().width = -2;
            ViewGroup.LayoutParams layoutParams = translateButton.getLayoutParams();
            DisplayManager displayManager = DisplayManager.f117298a;
            layoutParams.height = displayManager.m108240b(48);
            translateButton.setIconSize(displayManager.m108240b(32));
        }
        Resources resources = translateButton.getContext().getResources();
        Intrinsics.m151743i(resources, "getResources(...)");
        if (colors.m108906k(resources)) {
            Context context = translateButton.getContext();
            Intrinsics.m151743i(context, "getContext(...)");
            iM108902g = colors.m108899c(context);
        } else {
            Context context2 = translateButton.getContext();
            Intrinsics.m151743i(context2, "getContext(...)");
            iM108902g = colors.m108902g(context2);
        }
        translateButton.setBackgroundColor(iM108902g);
        if (prefs.m104949j(KeyValue.INSTANCE.m104914n())) {
            ViewGroup.LayoutParams layoutParams2 = translateButton.getLayoutParams();
            Intrinsics.m151742h(layoutParams2, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
            ((CoordinatorLayout.LayoutParams) layoutParams2).f34927d = 80;
        }
        translateButton.setOnClickListener(this);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m105407b(TranslateButtonController translateButtonController, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = false;
        }
        translateButtonController.m105408a(z2);
    }

    /* JADX INFO: renamed from: a */
    public final void m105408a(boolean phrase) {
        Translator translatorM102627a;
        int iM108899c;
        this.translateButton.setIconTint(null);
        if (phrase) {
            Translator.Companion companion = Translator.INSTANCE;
            String strM108260p = this.encrData.m108260p();
            if (strM108260p == null) {
                strM108260p = this.encrData.m108247A();
            }
            translatorM102627a = companion.m102627a(strM108260p);
        } else {
            translatorM102627a = Translator.INSTANCE.m102627a(this.encrData.m108247A());
        }
        if (translatorM102627a == TextTranslator.Text) {
            Colors colors = this.colors;
            Resources resources = this.translateButton.getContext().getResources();
            Intrinsics.m151743i(resources, "getResources(...)");
            if (colors.m108906k(resources)) {
                Colors colors2 = this.colors;
                Context context = this.translateButton.getContext();
                Intrinsics.m151743i(context, "getContext(...)");
                iM108899c = colors2.m108902g(context);
            } else {
                Colors colors3 = this.colors;
                Context context2 = this.translateButton.getContext();
                Intrinsics.m151743i(context2, "getContext(...)");
                iM108899c = colors3.m108899c(context2);
            }
            this.translateButton.setIconTint(ColorStateList.valueOf(iM108899c));
        }
        if (TranslatorExtensionsKt.m110172a(translatorM102627a) != this.lastLogo) {
            ExtendedFloatingActionButton extendedFloatingActionButton = this.translateButton;
            extendedFloatingActionButton.setIcon(AppCompatResources.m875b(extendedFloatingActionButton.getContext(), TranslatorExtensionsKt.m110172a(translatorM102627a)));
            this.lastLogo = TranslatorExtensionsKt.m110172a(translatorM102627a);
        }
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final ReaderText getSelectedReaderText() {
        return this.selectedReaderText;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final ExtendedFloatingActionButton getTranslateButton() {
        return this.translateButton;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final TranslationLayout getTranslationLayout() {
        return this.translationLayout;
    }

    /* JADX INFO: renamed from: f */
    public final void m105412f() {
        ViewExtensionsKt.m108796q(this.translateButton);
        this.actionMode = null;
        this.selectedReaderText = null;
    }

    /* JADX INFO: renamed from: g */
    public final void m105413g(ActionMode actionMode) {
        this.actionMode = actionMode;
    }

    /* JADX INFO: renamed from: h */
    public final void m105414h(ReaderText readerText) {
        this.selectedReaderText = readerText;
        ViewExtensionsKt.m108797r(this.translateButton);
        if (readerText != null) {
            this.prefs.m104932D(SBKey.DOUBLE_CLICK.f112593c, true);
        }
        if (readerText != null) {
            readerText.setCustomSelectionActionModeCallback(this.callback);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v2) {
        int iM105611Y;
        Integer numM105608U;
        ReaderText readerText;
        Intrinsics.m151744j(v2, "v");
        RecyclerView.LayoutManager layoutManager = this.pager.getLayoutManager();
        if (layoutManager instanceof ScrollLayoutManager) {
            iM105611Y = ((ScrollLayoutManager) layoutManager).findFirstVisibleItemPosition();
        } else {
            if (!(layoutManager instanceof PagesLayoutManager)) {
                throw new IllegalStateException("Unknown layout manager " + layoutManager);
            }
            iM105611Y = ((PagesLayoutManager) layoutManager).m105611Y();
        }
        RecyclerView.LayoutManager layoutManager2 = this.pager.getLayoutManager();
        if (layoutManager2 instanceof ScrollLayoutManager) {
            numM105608U = Integer.valueOf(((ScrollLayoutManager) layoutManager2).findLastVisibleItemPosition());
        } else {
            if (!(layoutManager2 instanceof PagesLayoutManager)) {
                throw new IllegalStateException("Unknown layout manager " + layoutManager2);
            }
            numM105608U = ((PagesLayoutManager) layoutManager2).m105608U();
        }
        ArrayList arrayList = new ArrayList();
        int iIntValue = numM105608U != null ? numM105608U.intValue() : iM105611Y;
        if (iM105611Y <= iIntValue) {
            while (true) {
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.pager.findViewHolderForAdapterPosition(iM105611Y);
                if (viewHolderFindViewHolderForAdapterPosition != null && (viewHolderFindViewHolderForAdapterPosition instanceof ParagraphHolder)) {
                    ParagraphHolder paragraphHolder = (ParagraphHolder) viewHolderFindViewHolderForAdapterPosition;
                    int length = ViewExtensionsKt.m108775H(paragraphHolder.getEn()).length();
                    int selectionStart = paragraphHolder.getEn().getSelectionStart();
                    if (selectionStart >= 0 && selectionStart <= length) {
                        int length2 = ViewExtensionsKt.m108775H(paragraphHolder.getEn()).length();
                        int selectionEnd = paragraphHolder.getEn().getSelectionEnd();
                        if (selectionEnd >= 0 && selectionEnd <= length2) {
                            arrayList.add(paragraphHolder.getEn());
                        }
                    }
                }
                if (iM105611Y == iIntValue) {
                    break;
                } else {
                    iM105611Y++;
                }
            }
        }
        if (arrayList.size() == 0) {
            Toast.makeText(v2.getContext(), R.string.f117690Z5, 1).show();
            this.translationLayout.mo110030b();
            ViewExtensionsKt.m108795p(this.translateButton);
            return;
        }
        ReaderText readerText2 = this.selectedReaderText;
        if (readerText2 == null || !readerText2.hasSelection()) {
            int size = arrayList.size();
            int i3 = 0;
            int i4 = 0;
            for (int i5 = 0; i5 < size; i5++) {
                String strSubstring = ((ReaderText) arrayList.get(i5)).getText().toString().substring(Math.min(((ReaderText) arrayList.get(i5)).getSelectionStart(), ((ReaderText) arrayList.get(i5)).getSelectionEnd()), Math.max(((ReaderText) arrayList.get(i5)).getSelectionStart(), ((ReaderText) arrayList.get(i5)).getSelectionEnd()));
                Intrinsics.m151743i(strSubstring, "substring(...)");
                if (!StringsKt.m158041n0(strSubstring) && !StringUtil.f107087a.m101065h(strSubstring)) {
                    i3++;
                    i4 = i5;
                }
            }
            if (i3 > 0) {
                Object obj = arrayList.get(i4);
                Intrinsics.m151741g(obj);
                readerText = (ReaderText) obj;
            } else {
                readerText = (ReaderText) CollectionsKt.m151093G0(arrayList);
            }
        } else {
            readerText = this.selectedReaderText;
            Intrinsics.m151741g(readerText);
        }
        this.selectedReaderText = null;
        int iMin = Math.min(readerText.getSelectionStart(), readerText.getSelectionEnd());
        int iMax = Math.max(readerText.getSelectionStart(), readerText.getSelectionEnd());
        String string = readerText.getText().toString();
        try {
            ActionMode actionMode = this.actionMode;
            if (actionMode != null) {
                actionMode.finish();
            }
        } catch (IndexOutOfBoundsException e3) {
            e3.printStackTrace();
        }
        try {
            String strSubstring2 = string.substring(iMin, iMax);
            Intrinsics.m151743i(strSubstring2, "substring(...)");
            try {
                TranslationLayout translationLayout = this.translationLayout;
                String strM105891a = ReaderSpanKt.m105891a(readerText, iMin);
                translationLayout.mo110029a(strSubstring2, Intrinsics.m151739e(strM105891a, strSubstring2) ? null : strM105891a, false);
            } catch (StringIndexOutOfBoundsException e4) {
                e = e4;
                string = strSubstring2;
                LoggerKt.m108355b(e, iMin + "->" + iMax + " " + ((Object) string) + " " + CollectionsKt.m151095I0(arrayList) + "|" + readerText);
            }
        } catch (StringIndexOutOfBoundsException e5) {
            e = e5;
        }
        readerText.setSelected(false);
        m105412f();
    }
}
