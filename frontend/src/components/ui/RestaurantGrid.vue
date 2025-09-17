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
                <v-btn :disabled="!selectedRow" style="margin-left: 5px;" @click="changeMenuItemPriceDialog = true" class="contrast-primary-text" small color="primary" >
                    <v-icon small>mdi-minus-circle-outline</v-icon>메뉴 가격 변경
                </v-btn>
                <v-dialog v-model="changeMenuItemPriceDialog" width="500">
                    <ChangeMenuItemPrice
                        @closeDialog="changeMenuItemPriceDialog = false"
                        @changeMenuItemPrice="changeMenuItemPrice"
                    ></ChangeMenuItemPrice>
                </v-dialog>
                <v-btn :disabled="!selectedRow" style="margin-left: 5px;" @click="updateMenuItemDialog = true" class="contrast-primary-text" small color="primary" >
                    <v-icon small>mdi-minus-circle-outline</v-icon>메뉴 수정
                </v-btn>
                <v-dialog v-model="updateMenuItemDialog" width="500">
                    <UpdateMenuItem
                        @closeDialog="updateMenuItemDialog = false"
                        @updateMenuItem="updateMenuItem"
                    ></UpdateMenuItem>
                </v-dialog>
                <v-btn :disabled="!selectedRow" style="margin-left: 5px;" @click="removeMenuItemDialog = true" class="contrast-primary-text" small color="primary" >
                    <v-icon small>mdi-minus-circle-outline</v-icon>메뉴 삭제
                </v-btn>
                <v-dialog v-model="removeMenuItemDialog" width="500">
                    <RemoveMenuItem
                        @closeDialog="removeMenuItemDialog = false"
                        @removeMenuItem="removeMenuItem"
                    ></RemoveMenuItem>
                </v-dialog>
                <v-btn style="margin-left: 5px;" @click="addMenuItemDialog = true" class="contrast-primary-text" small color="primary" >
                    <v-icon small>mdi-minus-circle-outline</v-icon>메뉴 추가
                </v-btn>
                <v-dialog v-model="addMenuItemDialog" width="500">
                    <AddMenuItem
                        @closeDialog="addMenuItemDialog = false"
                        @addMenuItem="addMenuItem"
                    ></AddMenuItem>
                </v-dialog>
            </div>
            <MenuDetails @search="search" style="margin-bottom: 10px; background-color: #ffffff;"></MenuDetails>
            <MenuList @search="search" style="margin-bottom: 10px; background-color: #ffffff;"></MenuList>
            <div class="mb-5 text-lg font-bold"></div>
            <div class="table-responsive">
                <v-table>
                    <thead>
                        <tr>
                        <th>Id</th>
                        <th>Name</th>
                        <th>MenuList</th>
                        <th>BusinessHours</th>
                        <th>IsActive</th>
                        <th>Status</th>
                        <th>CreatedAt</th>
                        <th>UpdatedAt</th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr v-for="(val, idx) in value" 
                            @click="changeSelectedRow(val)"
                            :key="val"  
                            :style="val === selectedRow ? 'background-color: rgb(var(--v-theme-primary), 0.2) !important;':''"
                        >
                            <td class="font-semibold">{{ idx + 1 }}</td>
                            <td class="whitespace-nowrap" label="Name">{{ val.name }}</td>
                            <td class="whitespace-nowrap" label="MenuList">
                                <span v-for="(name, index) in val.menuList" :key="index">
                                    {{ name }}<br>
                                </span>
                            </td>
                            <td class="whitespace-nowrap" label="BusinessHours">{{ val.businessHours }}</td>
                            <td class="whitespace-nowrap" label="IsActive">{{ val.isActive }}</td>
                            <td class="whitespace-nowrap" label="Status">{{ val.status }}</td>
                            <td class="whitespace-nowrap" label="CreatedAt">{{ val.createdAt }}</td>
                            <td class="whitespace-nowrap" label="UpdatedAt">{{ val.updatedAt }}</td>
                            <v-row class="ma-0 pa-4 align-center">
                                <v-spacer></v-spacer>
                                <Icon style="cursor: pointer;" icon="mi:delete" @click="deleteRow(val)" />
                            </v-row>
                        </tr>
                    </tbody>
                </v-table>
            </div>
            <MenuItemDetailGrid style="margin-top: 20px;" label="MenuList" offline v-if="selectedRow" v-model="selectedRow.menuList" :selectedRow="selectedRow"/>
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
                        <div style="color:white; font-size:17px; font-weight:700;">Restaurant 등록</div>
                        <v-spacer></v-spacer>
                        <v-icon
                            color="white"
                            small
                            @click="closeDialog()"
                        >mdi-close</v-icon>
                    </v-toolbar>
                    <v-card-text>
                        <Restaurant :offline="offline"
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
                        <div style="color:white; font-size:17px; font-weight:700;">Restaurant 수정</div>
                        <v-spacer></v-spacer>
                        <v-icon
                            color="white"
                            small
                            @click="closeDialog()"
                        >mdi-close</v-icon>
                    </v-toolbar>
                    <v-card-text>
                        <div>
                            <Number label="RestaurantId" v-model="selectedRow.restaurantId" :editMode="true"/>
                            <String label="Name" v-model="selectedRow.name" :editMode="true"/>
                            <String label="BusinessHours" v-model="selectedRow.businessHours" :editMode="true"/>
                            <Boolean label="IsActive" v-model="selectedRow.isActive" :editMode="true"/>
                            <Date label="CreatedAt" v-model="selectedRow.createdAt" :editMode="true"/>
                            <Date label="UpdatedAt" v-model="selectedRow.updatedAt" :editMode="true"/>
                            <RestaurantStatus offline label="Status" v-model="selectedRow.status" :editMode="true"/>
                            <MenuItemDetailGrid label="MenuList" offline v-model="selectedRow.menuList" :editMode="true"/>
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
    name: 'restaurantGrid',
    mixins:[BaseGrid],
    components:{
    },
    data: () => ({
        path: 'restaurants',
        changeMenuItemPriceDialog: false,
        updateMenuItemDialog: false,
        removeMenuItemDialog: false,
        addMenuItemDialog: false,
    }),
    watch: {
    },
    methods:{
        async changeMenuItemPrice(params){
            try{
                var path = "changeMenuItemPrice".toLowerCase();
                var temp = await this.repository.invoke(this.selectedRow, path, params)
                // 스넥바 관련 수정 필요
                // this.$EventBus.$emit('show-success','ChangeMenuItemPrice 성공적으로 처리되었습니다.')
                for(var i = 0; i< this.value.length; i++){
                    if(this.value[i] == this.selectedRow){
                        this.value[i] = temp.data
                    }
                }
                this.changeMenuItemPriceDialog = false
            }catch(e){
                console.log(e)
            }
        },
        async updateMenuItem(params){
            try{
                var path = "updateMenuItem".toLowerCase();
                var temp = await this.repository.invoke(this.selectedRow, path, params)
                // 스넥바 관련 수정 필요
                // this.$EventBus.$emit('show-success','UpdateMenuItem 성공적으로 처리되었습니다.')
                for(var i = 0; i< this.value.length; i++){
                    if(this.value[i] == this.selectedRow){
                        this.value[i] = temp.data
                    }
                }
                this.updateMenuItemDialog = false
            }catch(e){
                console.log(e)
            }
        },
        async removeMenuItem(params){
            try{
                var path = "removeMenuItem".toLowerCase();
                var temp = await this.repository.invoke(this.selectedRow, path, params)
                // 스넥바 관련 수정 필요
                // this.$EventBus.$emit('show-success','RemoveMenuItem 성공적으로 처리되었습니다.')
                for(var i = 0; i< this.value.length; i++){
                    if(this.value[i] == this.selectedRow){
                        this.value[i] = temp.data
                    }
                }
                this.removeMenuItemDialog = false
            }catch(e){
                console.log(e)
            }
        },
        async addMenuItem(params){
            try{
                var path = "addMenuItem".toLowerCase();
                var temp = await this.repository.invoke(this.selectedRow, path, params)
                // 스넥바 관련 수정 필요
                // this.$EventBus.$emit('show-success','AddMenuItem 성공적으로 처리되었습니다.')
                for(var i = 0; i< this.value.length; i++){
                    if(this.value[i] == this.selectedRow){
                        this.value[i] = temp.data
                    }
                }
                this.addMenuItemDialog = false
            }catch(e){
                console.log(e)
            }
        },
    }
}

</script>