package com.bykv.p040vk.openvk.preload.geckox.model;

import com.bykv.p040vk.openvk.preload.p054a.p055a.InterfaceC5510c;
import com.json.C14170v8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class CheckRequestBodyModel {

    @InterfaceC5510c(m55780a = "common")
    private Common common;

    @InterfaceC5510c(m55780a = "custom")
    private Map<String, Map<String, Object>> custom;

    @InterfaceC5510c(m55780a = "deployment")
    private Map<String, List<ChannelInfo>> deployment;

    @InterfaceC5510c(m55780a = "deployments")
    private Map<String, Object> deployments;

    @InterfaceC5510c(m55780a = "local")
    private Map<String, Map<String, LocalChannel>> local;

    /* JADX INFO: loaded from: classes.dex */
    public static class Channel {

        @InterfaceC5510c(m55780a = "c")
        String channelName;

        @InterfaceC5510c(m55780a = "l_v")
        public String localVersion;

        public Channel(String str) {
            this.channelName = str;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    public static class ChannelInfo {

        @InterfaceC5510c(m55780a = "channel")
        private String channel;

        @InterfaceC5510c(m55780a = "local_version")
        private long localVersion;

        public ChannelInfo(String str, long j3) {
            this.channel = str;
            this.localVersion = j3;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public static class Channels {

        @InterfaceC5510c(m55780a = "channels")
        public List<Channel> channels = new ArrayList();
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class Group {

        @InterfaceC5510c(m55780a = "group_name")
        public String groupName;

        @InterfaceC5510c(m55780a = "target_channels")
        public List<TargetChannel> targetChannels;
    }

    /* JADX INFO: loaded from: classes10.dex */
    public enum GroupType {
        NORMAL("normal"),
        HIGHPRIORITY("high_priority");

        private String value;

        GroupType(String str) {
            this.value = str;
        }

        public final String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    public static class LocalChannel {

        @InterfaceC5510c(m55780a = "l_v")
        public Long localVersion;
    }

    /* JADX INFO: loaded from: classes.dex */
    public static class ProcessorParams {

        @InterfaceC5510c(m55780a = C14170v8.i.f104218D)
        public String domain;
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class TargetChannel {

        @InterfaceC5510c(m55780a = "c")
        public String channelName;

        @InterfaceC5510c(m55780a = "t_v")
        public Long targetVersion;

        public TargetChannel() {
        }

        public TargetChannel(String str) {
            this.channelName = str;
        }

        public TargetChannel(String str, Long l2) {
            this.channelName = str;
            this.targetVersion = l2;
        }
    }

    public void putChannelInfo(String str, List<ChannelInfo> list) {
        if (this.deployment == null) {
            this.deployment = new HashMap();
        }
        this.deployment.put(str, list);
    }

    public void setCommon(Common common) {
        this.common = common;
    }

    public void setCustom(Map<String, Map<String, Object>> map) {
        this.custom = map;
    }

    public void setDeployments(Map<String, Object> map) {
        this.deployments = map;
    }

    public void setLocal(Map<String, Map<String, LocalChannel>> map) {
        this.local = map;
    }
}
