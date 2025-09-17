<template>
  <v-container fluid>
    <v-row>
      <v-card
          v-for="(card, index) in cards"
          :key="index"
          class="mx-auto"
          style="height:300px; width:300px; margin-bottom:20px;"
          outlined
      >
        <v-list-item>
          <v-icon style="margin-top: 30%; margin-left: 37.5%;" color="primary" size="64">mdi-apps</v-icon>
        </v-list-item>
        <v-card-actions>
          <v-btn
              class="mx-auto"
              outlined
              rounded
              :to="card.link"
              style="font-weight:500; font-size:20px; border:solid 2px; max-width:250px; overflow:hidden; margin-top: 10%;"
          >
              {{ card.text }}
          </v-btn>
        </v-card-actions>
      </v-card>
    </v-row>
  </v-container>
</template>

<script>
export default {
  name: 'Index',
  data: () => ({
    cards: [
      {
          text: "사용자",
          link: "/users",
      },
      {
          text: "사용자 목록 조회",
          link: "/userLists",
      },
      {
          text: "사용자 상세 정보 조회",
          link: "/userDetails",
      },
      {
          text: "주문",
          link: "/orders",
      },
      {
          text: "음식점",
          link: "/restaurants",
      },
      {
          text: "주문 상세 조회",
          link: "/orderDetails",
      },
      {
          text: "주문 목록 조회",
          link: "/orderLists",
      },
      {
          text: "배달 실시간 추적",
          link: "/deliveryTrackings",
      },
      {
          text: "메뉴 상세 조회",
          link: "/menuDetails",
      },
      {
          text: "음식점 메뉴 목록 조회",
          link: "/menuLists",
      },
    ],
  }),
};
</script>
