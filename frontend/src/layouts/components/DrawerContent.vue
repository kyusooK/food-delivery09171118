<script setup>
import {
  VerticalNavLink,
  VerticalNavSectionTitle,
} from '@layouts'
</script>

<template>
    <ul>
        <VerticalNavSectionTitle :item="{ heading: '사용자/음식점/배달원 관리' }" />
        <VerticalNavLink
            :item="{
                title: '사용자',
                to: '/users',
            }"
        />
        <VerticalNavLink
            :item="{
                title: '사용자 목록 조회',
                to: '/userLists',
            }"
        />
        <VerticalNavLink
            :item="{
                title: '사용자 상세 정보 조회',
                to: '/userDetails',
            }"
        />
        <VerticalNavSectionTitle :item="{ heading: '주문/배달 관리' }" />
        <VerticalNavLink
            :item="{
                title: '주문',
                to: '/orders',
            }"
        />
        <VerticalNavLink
            :item="{
                title: '음식점',
                to: '/restaurants',
            }"
        />
        <VerticalNavLink
            :item="{
                title: '주문 상세 조회',
                to: '/orderDetails',
            }"
        />
        <VerticalNavLink
            :item="{
                title: '주문 목록 조회',
                to: '/orderLists',
            }"
        />
        <VerticalNavLink
            :item="{
                title: '배달 실시간 추적',
                to: '/deliveryTrackings',
            }"
        />
        <VerticalNavLink
            :item="{
                title: '메뉴 상세 조회',
                to: '/menuDetails',
            }"
        />
        <VerticalNavLink
            :item="{
                title: '음식점 메뉴 목록 조회',
                to: '/menuLists',
            }"
        />
    </ul>
</template>
