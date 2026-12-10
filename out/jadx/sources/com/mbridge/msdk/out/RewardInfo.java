package com.mbridge.msdk.out;

import com.mbridge.msdk.system.NoProGuard;
import java.io.Serializable;

/* JADX INFO: loaded from: classes6.dex */
public class RewardInfo implements NoProGuard, Serializable {
    private boolean isCompleteView;
    private int rewardAlertStatus;
    private String rewardAmount;
    private String rewardName;

    public RewardInfo(boolean z2, int i3) {
        this.isCompleteView = z2;
        this.rewardAlertStatus = i3;
    }

    public RewardInfo(boolean z2, String str, String str2) {
        this.isCompleteView = z2;
        this.rewardName = str;
        this.rewardAmount = str2;
    }

    public RewardInfo(boolean z2, String str, String str2, int i3) {
        this.isCompleteView = z2;
        this.rewardName = str;
        this.rewardAmount = str2;
        this.rewardAlertStatus = i3;
    }

    public int getRewardAlertStatus() {
        return this.rewardAlertStatus;
    }

    public String getRewardAmount() {
        return this.rewardAmount;
    }

    public String getRewardName() {
        return this.rewardName;
    }

    public boolean isCompleteView() {
        return this.isCompleteView;
    }

    public void setCompleteView(boolean z2) {
        this.isCompleteView = z2;
    }

    public void setRewardAlertStatus(int i3) {
        this.rewardAlertStatus = i3;
    }

    public void setRewardAmount(String str) {
        this.rewardAmount = str;
    }

    public void setRewardName(String str) {
        this.rewardName = str;
    }

    public String toString() {
        return "RewardInfo{isCompleteView=" + this.isCompleteView + ", rewardName='" + this.rewardName + "', rewardAmount='" + this.rewardAmount + "', rewardAlertStatus=" + this.rewardAlertStatus + '}';
    }
}
