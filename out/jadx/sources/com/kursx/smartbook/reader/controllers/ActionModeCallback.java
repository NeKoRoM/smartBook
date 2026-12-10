package com.kursx.smartbook.reader.controllers;

import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import com.json.C14170v8;
import com.kursx.smartbook.common.StringUtil;
import com.kursx.smartbook.reader.R;
import com.kursx.smartbook.reader.span.ReaderSpanKt;
import com.kursx.smartbook.shared.ReaderText;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.translation.TranslationLayout;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fJ\u001f\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0019\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m150671d2 = {"Lcom/kursx/smartbook/reader/controllers/ActionModeCallback;", "Landroid/view/ActionMode$Callback;", "Lcom/kursx/smartbook/reader/controllers/TranslateButtonController;", "translateButtonController", "<init>", "(Lcom/kursx/smartbook/reader/controllers/TranslateButtonController;)V", "Landroid/view/ActionMode;", C14170v8.a.f104004s, "Landroid/view/Menu;", "menu", "", "onCreateActionMode", "(Landroid/view/ActionMode;Landroid/view/Menu;)Z", "onPrepareActionMode", "Landroid/view/MenuItem;", "item", "onActionItemClicked", "(Landroid/view/ActionMode;Landroid/view/MenuItem;)Z", "", "onDestroyActionMode", "(Landroid/view/ActionMode;)V", "a", "Lcom/kursx/smartbook/reader/controllers/TranslateButtonController;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "created", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ActionModeCallback implements ActionMode.Callback {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final TranslateButtonController translateButtonController;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private boolean created;

    public ActionModeCallback(TranslateButtonController translateButtonController) {
        Intrinsics.m151744j(translateButtonController, "translateButtonController");
        this.translateButtonController = translateButtonController;
    }

    @Override // android.view.ActionMode.Callback
    public boolean onActionItemClicked(ActionMode mode, MenuItem item) {
        Intrinsics.m151744j(mode, "mode");
        Intrinsics.m151744j(item, "item");
        if (item.getItemId() != R.id.f112827f) {
            return false;
        }
        ReaderText selectedReaderText = this.translateButtonController.getSelectedReaderText();
        if (selectedReaderText != null) {
            int iMin = Math.min(selectedReaderText.getSelectionStart(), selectedReaderText.getSelectionEnd());
            int iMax = Math.max(selectedReaderText.getSelectionStart(), selectedReaderText.getSelectionEnd());
            if (iMin >= 0 && iMax > 0) {
                TranslationLayout translationLayout = this.translateButtonController.getTranslationLayout();
                String strSubstring = selectedReaderText.getText().toString().substring(iMin, iMax);
                Intrinsics.m151743i(strSubstring, "substring(...)");
                translationLayout.mo110029a(strSubstring, ReaderSpanKt.m105891a(selectedReaderText, iMin), false);
            }
        }
        try {
            mode.finish();
            return true;
        } catch (IndexOutOfBoundsException e3) {
            e3.printStackTrace();
            return true;
        }
    }

    @Override // android.view.ActionMode.Callback
    public boolean onCreateActionMode(ActionMode mode, Menu menu) {
        Intrinsics.m151744j(mode, "mode");
        Intrinsics.m151744j(menu, "menu");
        this.created = true;
        if (this.translateButtonController.getTranslateButton().getVisibility() != 0) {
            ViewExtensionsKt.m108797r(this.translateButtonController.getTranslateButton());
        }
        this.translateButtonController.m105413g(mode);
        MenuInflater menuInflater = mode.getMenuInflater();
        if (menuInflater != null) {
            menuInflater.inflate(R.menu.f112869a, menu);
        }
        return true;
    }

    @Override // android.view.ActionMode.Callback
    public void onDestroyActionMode(ActionMode mode) {
        Intrinsics.m151744j(mode, "mode");
        if (this.created) {
            this.translateButtonController.m105412f();
        }
        this.created = false;
    }

    @Override // android.view.ActionMode.Callback
    public boolean onPrepareActionMode(ActionMode mode, Menu menu) {
        Intrinsics.m151744j(mode, "mode");
        Intrinsics.m151744j(menu, "menu");
        if (this.translateButtonController.getTranslateButton().getVisibility() != 0) {
            ViewExtensionsKt.m108797r(this.translateButtonController.getTranslateButton());
        }
        ReaderText selectedReaderText = this.translateButtonController.getSelectedReaderText();
        if (selectedReaderText == null) {
            return false;
        }
        int iMin = Math.min(selectedReaderText.getSelectionStart(), selectedReaderText.getSelectionEnd());
        int iMax = Math.max(selectedReaderText.getSelectionStart(), selectedReaderText.getSelectionEnd());
        if (iMin < 0 || iMax <= 0) {
            return false;
        }
        String strSubstring = selectedReaderText.getText().toString().substring(iMin, iMax);
        Intrinsics.m151743i(strSubstring, "substring(...)");
        this.translateButtonController.m105408a(StringUtil.f107087a.m101064g(StringsKt.m158044o1(strSubstring).toString()));
        return false;
    }
}
