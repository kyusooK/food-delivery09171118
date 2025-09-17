<template>
    <v-container>
        <v-snackbar
            v-model="snackbar.status"
            :timeout="snackbar.timeout"
            :color="snackbar.color"
        >
            
            <v-btn style="margin-left: 80px;" text @click="snackbar.status = false">
                Close
            </v-btn>
        </v-snackbar>
        <div class="panel">
            <div class="gs-bundle-of-buttons" style="max-height:10vh;">
                <v-btn @click="addNewRow" @class="contrast-primary-text" small color="primary">
                    <v-icon small style="margin-left: -5px;">mdi-plus</v-icon>등록
                </v-btn>
                <v-btn :disabled="!selectedRow" style="margin-left: 5px;" @click="openEditDialog()" class="contrast-primary-text" small color="primary">
                    <v-icon small>mdi-pencil</v-icon>수정
                </v-btn>
                <v-btn style="margin-left: 5px;" @click="placeOrderDialog = true" class="contrast-primary-text" small color="primary" >
                    <v-icon small>mdi-minus-circle-outline</v-icon>주문 생성
                </v-btn>
                <v-dialog v-model="placeOrderDialog" width="500">
                    <PlaceOrder
                        @closeDialog="placeOrderDialog = false"
                        @placeOrder="placeOrder"
                    ></PlaceOrder>
                </v-dialog>
                <v-btn style="margin-left: 5px;" @click="requestDeliveryDialog = true" class="contrast-primary-text" small color="primary" >
                    <v-icon small>mdi-minus-circle-outline</v-icon>배달 요청
                </v-btn>
                <v-dialog v-model="requestDeliveryDialog" width="500">
                    <RequestDelivery
                        @closeDialog="requestDeliveryDialog = false"
                        @requestDelivery="requestDelivery"
                    ></RequestDelivery>
                </v-dialog>
                <v-btn :disabled="!selectedRow" style="margin-left: 5px;" @click="pickupOrderDialog = true" class="contrast-primary-text" small color="primary" >
                    <v-icon small>mdi-minus-circle-outline</v-icon>음식 픽업 완료
                </v-btn>
                <v-dialog v-model="pickupOrderDialog" width="500">
                    <PickupOrder
                        @closeDialog="pickupOrderDialog = false"
                        @pickupOrder="pickupOrder"
                    ></PickupOrder>
                </v-dialog>
                <v-btn :disabled="!selectedRow" style="margin-left: 5px;" @click="startDeliveryDialog = true" class="contrast-primary-text" small color="primary" >
                    <v-icon small>mdi-minus-circle-outline</v-icon>배달 시작
                </v-btn>
                <v-dialog v-model="startDeliveryDialog" width="500">
                    <StartDelivery
                        @closeDialog="startDeliveryDialog = false"
                        @startDelivery="startDelivery"
                    ></StartDelivery>
                </v-dialog>
                <v-btn :disabled="!selectedRow" style="margin-left: 5px;" @click="acceptOrderByRestaurantDialog = true" class="contrast-primary-text" small color="primary" >
                    <v-icon small>mdi-minus-circle-outline</v-icon>음식점 주문 수락
                </v-btn>
                <v-dialog v-model="acceptOrderByRestaurantDialog" width="500">
                    <AcceptOrderByRestaurant
                        @closeDialog="acceptOrderByRestaurantDialog = false"
                        @acceptOrderByRestaurant="acceptOrderByRestaurant"
                    ></AcceptOrderByRestaurant>
                </v-dialog>
                <v-btn :disabled="!selectedRow" style="margin-left: 5px;" @click="completeDeliveryDialog = true" class="contrast-primary-text" small color="primary" >
                    <v-icon small>mdi-minus-circle-outline</v-icon>배달 완료
                </v-btn>
                <v-dialog v-model="completeDeliveryDialog" width="500">
                    <CompleteDelivery
                        @closeDialog="completeDeliveryDialog = false"
                        @completeDelivery="completeDelivery"
                    ></CompleteDelivery>
                </v-dialog>
                <v-btn :disabled="!selectedRow" style="margin-left: 5px;" @click="cancelOrderDialog = true" class="contrast-primary-text" small color="primary" >
                    <v-icon small>mdi-minus-circle-outline</v-icon>주문 취소
                </v-btn>
                <v-dialog v-model="cancelOrderDialog" width="500">
                    <CancelOrder
                        @closeDialog="cancelOrderDialog = false"
                        @cancelOrder="cancelOrder"
                    ></CancelOrder>
                </v-dialog>
                <v-btn :disabled="!selectedRow" style="margin-left: 5px;" @click="rejectDeliveryDialog = true" class="contrast-primary-text" small color="primary" >
                    <v-icon small>mdi-minus-circle-outline</v-icon>배달 거절
                </v-btn>
                <v-dialog v-model="rejectDeliveryDialog" width="500">
                    <RejectDelivery
                        @closeDialog="rejectDeliveryDialog = false"
                        @rejectDelivery="rejectDelivery"
                    ></RejectDelivery>
                </v-dialog>
                <v-btn :disabled="!selectedRow" style="margin-left: 5px;" @click="acceptDeliveryDialog = true" class="contrast-primary-text" small color="primary" >
                    <v-icon small>mdi-minus-circle-outline</v-icon>배달 수락
                </v-btn>
                <v-dialog v-model="acceptDeliveryDialog" width="500">
                    <AcceptDelivery
                        @closeDialog="acceptDeliveryDialog = false"
                        @acceptDelivery="acceptDelivery"
                    ></AcceptDelivery>
                </v-dialog>
                <v-btn :disabled="!selectedRow" style="margin-left: 5px;" @click="rejectOrderByRestaurantDialog = true" class="contrast-primary-text" small color="primary" >
                    <v-icon small>mdi-minus-circle-outline</v-icon>음식점 주문 거절
                </v-btn>
                <v-dialog v-model="rejectOrderByRestaurantDialog" width="500">
                    <RejectOrderByRestaurant
                        @closeDialog="rejectOrderByRestaurantDialog = false"
                        @rejectOrderByRestaurant="rejectOrderByRestaurant"
                    ></RejectOrderByRestaurant>
                </v-dialog>
                <v-btn :disabled="!selectedRow" style="margin-left: 5px;" @click="prepareOrderDialog = true" class="contrast-primary-text" small color="primary" >
                    <v-icon small>mdi-minus-circle-outline</v-icon>주문 준비 완료
                </v-btn>
                <v-dialog v-model="prepareOrderDialog" width="500">
                    <PrepareOrder
                        @closeDialog="prepareOrderDialog = false"
                        @prepareOrder="prepareOrder"
                    ></PrepareOrder>
                </v-dialog>
                <v-btn style="margin-left: 5px;" @click="requestPaymentDialog = true" class="contrast-primary-text" small color="primary" >
                    <v-icon small>mdi-minus-circle-outline</v-icon>결제 요청
                </v-btn>
                <v-dialog v-model="requestPaymentDialog" width="500">
                    <RequestPayment
                        @closeDialog="requestPaymentDialog = false"
                        @requestPayment="requestPayment"
                    ></RequestPayment>
                </v-dialog>
            </div>
            <OrderDetails @search="search" style="margin-bottom: 10px; background-color: #ffffff;"></OrderDetails>
            <OrderList @search="search" style="margin-bottom: 10px; background-color: #ffffff;"></OrderList>
            <DeliveryTracking @search="search" style="margin-bottom: 10px; background-color: #ffffff;"></DeliveryTracking>
            <div class="mb-5 text-lg font-bold"></div>
            <div class="table-responsive">
                <v-table>
                    <thead>
                        <tr>
                        <th>Id</th>
                        <th>CustomerId</th>
                        <th>RestaurantId</th>
                        <th>MenuItems</th>
                        <th>TotalPrice</th>
                        <th>PaymentMethod</th>
                        <th>PaymentStatus</th>
                        <th>OrderStatus</th>
                        <th>DeliveryStatus</th>
                        <th>DeliveryRiderId</th>
                        <th>ExpectedDeliveryTime</th>
                        <th>DeliveryTracking</th>
                        <th>OrderCreatedAt</th>
                        <th>OrderUpdatedAt</th>
                        <th>UserId</th>
                        <th>음식점</th>
                        <th>사용자</th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr v-for="(val, idx) in value" 
                            @click="changeSelectedRow(val)"
                            :key="val"  
                            :style="val === selectedRow ? 'background-color: rgb(var(--v-theme-primary), 0.2) !important;':''"
                        >
                            <td class="font-semibold">{{ idx + 1 }}</td>
                            <td class="whitespace-nowrap" label="CustomerId">{{ val.customerId }}</td>
                            <td class="whitespace-nowrap" label="RestaurantId">{{ val.restaurantId }}</td>
                            <td class="whitespace-nowrap" label="MenuItems">
                                <span v-for="(name, index) in val.menuItems" :key="index">
                                    {{ name }}<br>
                                </span>
                            </td>
                            <td class="whitespace-nowrap" label="TotalPrice">{{ val.totalPrice }}</td>
                            <td class="whitespace-nowrap" label="PaymentMethod">{{ val.paymentMethod }}</td>
                            <td class="whitespace-nowrap" label="PaymentStatus">{{ val.paymentStatus }}</td>
                            <td class="whitespace-nowrap" label="OrderStatus">{{ val.orderStatus }}</td>
                            <td class="whitespace-nowrap" label="DeliveryStatus">{{ val.deliveryStatus }}</td>
                            <td class="whitespace-nowrap" label="DeliveryRiderId">{{ val.deliveryRiderId }}</td>
                            <td class="whitespace-nowrap" label="ExpectedDeliveryTime">{{ val.expectedDeliveryTime }}</td>
                            <td class="whitespace-nowrap" label="DeliveryTracking">{{ val.deliveryTracking }}</td>
                            <td class="whitespace-nowrap" label="OrderCreatedAt">{{ val.orderCreatedAt }}</td>
                            <td class="whitespace-nowrap" label="OrderUpdatedAt">{{ val.orderUpdatedAt }}</td>
                            <td class="whitespace-nowrap" label="UserId">{{ val.userId }}</td>
                            <td class="whitespace-nowrap" label="음식점">
                                <RestaurantId :editMode="editMode" v-model="val.restaurantId"></RestaurantId>
                            </td>
                            <td class="whitespace-nowrap" label="사용자">
                                <UserId :editMode="editMode" v-model="val.userId"></UserId>
                            </td>
                            <v-row class="ma-0 pa-4 align-center">
                                <v-spacer></v-spacer>
                                <Icon style="cursor: pointer;" icon="mi:delete" @click="deleteRow(val)" />
                            </v-row>
                        </tr>
                    </tbody>
                </v-table>
            </div>
            <OrderMenuItemDetailGrid style="margin-top: 20px;" label="MenuItems" offline v-if="selectedRow" v-model="selectedRow.menuItems" :selectedRow="selectedRow"/>
        </div>
        <v-col>
            <v-dialog
                v-model="openDialog"
                transition="dialog-bottom-transition"
                width="35%"
            >
                <v-card>
                    <v-toolbar
                        color="primary"
                        class="elevation-0 pa-4"
                        height="50px"
                    >
                        <div style="color:white; font-size:17px; font-weight:700;">Order 등록</div>
                        <v-spacer></v-spacer>
                        <v-icon
                            color="white"
                            small
                            @click="closeDialog()"
                        >mdi-close</v-icon>
                    </v-toolbar>
                    <v-card-text>
                        <Order :offline="offline"
                            :isNew="!value.idx"
                            :editMode="true"
                            :inList="false"
                            v-model="newValue"
                            @add="append"
                        />
                    </v-card-text>
                </v-card>
            </v-dialog>
            <v-dialog
                v-model="editDialog"
                transition="dialog-bottom-transition"
                width="35%"
            >
                <v-card>
                    <v-toolbar
                        color="primary"
                        class="elevation-0 pa-4"
                        height="50px"
                    >
                        <div style="color:white; font-size:17px; font-weight:700;">Order 수정</div>
                        <v-spacer></v-spacer>
                        <v-icon
                            color="white"
                            small
                            @click="closeDialog()"
                        >mdi-close</v-icon>
                    </v-toolbar>
                    <v-card-text>
                        <div>
                            <Number label="OrderId" v-model="selectedRow.orderId" :editMode="true"/>
                            <Number label="CustomerId" v-model="selectedRow.customerId" :editMode="true"/>
                            <Number label="TotalPrice" v-model="selectedRow.totalPrice" :editMode="true"/>
                            <String label="PaymentMethod" v-model="selectedRow.paymentMethod" :editMode="true"/>
                            <Number label="DeliveryRiderId" v-model="selectedRow.deliveryRiderId" :editMode="true"/>
                            <Date label="ExpectedDeliveryTime" v-model="selectedRow.expectedDeliveryTime" :editMode="true"/>
                            <Date label="OrderCreatedAt" v-model="selectedRow.orderCreatedAt" :editMode="true"/>
                            <Date label="OrderUpdatedAt" v-model="selectedRow.orderUpdatedAt" :editMode="true"/>
                            <RestaurantId offline label="RestaurantId" v-model="selectedRow.restaurantId" :editMode="true"/>
                            <PaymentStatus offline label="PaymentStatus" v-model="selectedRow.paymentStatus" :editMode="true"/>
                            <OrderStatus offline label="OrderStatus" v-model="selectedRow.orderStatus" :editMode="true"/>
                            <DeliveryStatus offline label="DeliveryStatus" v-model="selectedRow.deliveryStatus" :editMode="true"/>
                            <DeliveryTracking offline label="DeliveryTracking" v-model="selectedRow.deliveryTracking" :editMode="true"/>
                            <UserId offline label="UserId" v-model="selectedRow.userId" :editMode="true"/>
                            <OrderMenuItemDetailGrid label="MenuItems" offline v-model="selectedRow.menuItems" :editMode="true"/>
                            <v-divider class="border-opacity-100 my-divider"></v-divider>
                            <v-layout row justify-end>
                                <v-btn
                                    width="64px"
                                    color="primary"
                                    @click="save"
                                >
                                    수정
                                </v-btn>
                            </v-layout>
                        </div>
                    </v-card-text>
                </v-card>
            </v-dialog>
        </v-col>
    </v-container>
</template>

<script>
import { ref } from 'vue';
import { useTheme } from 'vuetify';
import BaseGrid from '../base-ui/BaseGrid.vue'


export default {
    name: 'orderGrid',
    mixins:[BaseGrid],
    components:{
    },
    data: () => ({
        path: 'orders',
        placeOrderDialog: false,
        requestDeliveryDialog: false,
        pickupOrderDialog: false,
        startDeliveryDialog: false,
        acceptOrderByRestaurantDialog: false,
        completeDeliveryDialog: false,
        cancelOrderDialog: false,
        rejectDeliveryDialog: false,
        acceptDeliveryDialog: false,
        rejectOrderByRestaurantDialog: false,
        prepareOrderDialog: false,
        requestPaymentDialog: false,
    }),
    watch: {
    },
    methods:{
        async placeOrder(params){
            try{
                var path = "placeOrder".toLowerCase();
                var temp = await this.repository.invoke(this.selectedRow, path, params)
                // 스넥바 관련 수정 필요
                // this.$EventBus.$emit('show-success','PlaceOrder 성공적으로 처리되었습니다.')
                for(var i = 0; i< this.value.length; i++){
                    if(this.value[i] == this.selectedRow){
                        this.value[i] = temp.data
                    }
                }
                this.placeOrderDialog = false
            }catch(e){
                console.log(e)
            }
        },
        async requestDelivery(params){
            try{
                var path = "requestDelivery".toLowerCase();
                var temp = await this.repository.invoke(this.selectedRow, path, params)
                // 스넥바 관련 수정 필요
                // this.$EventBus.$emit('show-success','RequestDelivery 성공적으로 처리되었습니다.')
                for(var i = 0; i< this.value.length; i++){
                    if(this.value[i] == this.selectedRow){
                        this.value[i] = temp.data
                    }
                }
                this.requestDeliveryDialog = false
            }catch(e){
                console.log(e)
            }
        },
        async pickupOrder(params){
            try{
                var path = "pickupOrder".toLowerCase();
                var temp = await this.repository.invoke(this.selectedRow, path, params)
                // 스넥바 관련 수정 필요
                // this.$EventBus.$emit('show-success','PickupOrder 성공적으로 처리되었습니다.')
                for(var i = 0; i< this.value.length; i++){
                    if(this.value[i] == this.selectedRow){
                        this.value[i] = temp.data
                    }
                }
                this.pickupOrderDialog = false
            }catch(e){
                console.log(e)
            }
        },
        async startDelivery(params){
            try{
                var path = "startDelivery".toLowerCase();
                var temp = await this.repository.invoke(this.selectedRow, path, params)
                // 스넥바 관련 수정 필요
                // this.$EventBus.$emit('show-success','StartDelivery 성공적으로 처리되었습니다.')
                for(var i = 0; i< this.value.length; i++){
                    if(this.value[i] == this.selectedRow){
                        this.value[i] = temp.data
                    }
                }
                this.startDeliveryDialog = false
            }catch(e){
                console.log(e)
            }
        },
        async acceptOrderByRestaurant(params){
            try{
                var path = "acceptOrderByRestaurant".toLowerCase();
                var temp = await this.repository.invoke(this.selectedRow, path, params)
                // 스넥바 관련 수정 필요
                // this.$EventBus.$emit('show-success','AcceptOrderByRestaurant 성공적으로 처리되었습니다.')
                for(var i = 0; i< this.value.length; i++){
                    if(this.value[i] == this.selectedRow){
                        this.value[i] = temp.data
                    }
                }
                this.acceptOrderByRestaurantDialog = false
            }catch(e){
                console.log(e)
            }
        },
        async completeDelivery(params){
            try{
                var path = "completeDelivery".toLowerCase();
                var temp = await this.repository.invoke(this.selectedRow, path, params)
                // 스넥바 관련 수정 필요
                // this.$EventBus.$emit('show-success','CompleteDelivery 성공적으로 처리되었습니다.')
                for(var i = 0; i< this.value.length; i++){
                    if(this.value[i] == this.selectedRow){
                        this.value[i] = temp.data
                    }
                }
                this.completeDeliveryDialog = false
            }catch(e){
                console.log(e)
            }
        },
        async cancelOrder(params){
            try{
                var path = "cancelOrder".toLowerCase();
                var temp = await this.repository.invoke(this.selectedRow, path, params)
                // 스넥바 관련 수정 필요
                // this.$EventBus.$emit('show-success','CancelOrder 성공적으로 처리되었습니다.')
                for(var i = 0; i< this.value.length; i++){
                    if(this.value[i] == this.selectedRow){
                        this.value[i] = temp.data
                    }
                }
                this.cancelOrderDialog = false
            }catch(e){
                console.log(e)
            }
        },
        async rejectDelivery(params){
            try{
                var path = "rejectDelivery".toLowerCase();
                var temp = await this.repository.invoke(this.selectedRow, path, params)
                // 스넥바 관련 수정 필요
                // this.$EventBus.$emit('show-success','RejectDelivery 성공적으로 처리되었습니다.')
                for(var i = 0; i< this.value.length; i++){
                    if(this.value[i] == this.selectedRow){
                        this.value[i] = temp.data
                    }
                }
                this.rejectDeliveryDialog = false
            }catch(e){
                console.log(e)
            }
        },
        async acceptDelivery(params){
            try{
                var path = "acceptDelivery".toLowerCase();
                var temp = await this.repository.invoke(this.selectedRow, path, params)
                // 스넥바 관련 수정 필요
                // this.$EventBus.$emit('show-success','AcceptDelivery 성공적으로 처리되었습니다.')
                for(var i = 0; i< this.value.length; i++){
                    if(this.value[i] == this.selectedRow){
                        this.value[i] = temp.data
                    }
                }
                this.acceptDeliveryDialog = false
            }catch(e){
                console.log(e)
            }
        },
        async rejectOrderByRestaurant(params){
            try{
                var path = "rejectOrderByRestaurant".toLowerCase();
                var temp = await this.repository.invoke(this.selectedRow, path, params)
                // 스넥바 관련 수정 필요
                // this.$EventBus.$emit('show-success','RejectOrderByRestaurant 성공적으로 처리되었습니다.')
                for(var i = 0; i< this.value.length; i++){
                    if(this.value[i] == this.selectedRow){
                        this.value[i] = temp.data
                    }
                }
                this.rejectOrderByRestaurantDialog = false
            }catch(e){
                console.log(e)
            }
        },
        async prepareOrder(params){
            try{
                var path = "prepareOrder".toLowerCase();
                var temp = await this.repository.invoke(this.selectedRow, path, params)
                // 스넥바 관련 수정 필요
                // this.$EventBus.$emit('show-success','PrepareOrder 성공적으로 처리되었습니다.')
                for(var i = 0; i< this.value.length; i++){
                    if(this.value[i] == this.selectedRow){
                        this.value[i] = temp.data
                    }
                }
                this.prepareOrderDialog = false
            }catch(e){
                console.log(e)
            }
        },
        async requestPayment(params){
            try{
                var path = "requestPayment".toLowerCase();
                var temp = await this.repository.invoke(this.selectedRow, path, params)
                // 스넥바 관련 수정 필요
                // this.$EventBus.$emit('show-success','RequestPayment 성공적으로 처리되었습니다.')
                for(var i = 0; i< this.value.length; i++){
                    if(this.value[i] == this.selectedRow){
                        this.value[i] = temp.data
                    }
                }
                this.requestPaymentDialog = false
            }catch(e){
                console.log(e)
            }
        },
    }
}

</script>