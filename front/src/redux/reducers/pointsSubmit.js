// pointsSubmit.js
import { createSlice, createAsyncThunk } from '@reduxjs/toolkit';
import { useDispatch } from 'react-redux';
import {addPoint} from "./pointsReducer";

// Асинхронное действие для отправки точки на сервер

export const fetchPoints = createAsyncThunk('points/fetchPoints', async (_, thunkAPI) => {
    const response = await fetch('http://localhost:8080/web4_EE/rest-server/points', {
        credentials: 'include',
    });

    if (!response.ok) {
        throw new Error('Failed to fetch points');
    }

    return await response.json();
});


export const submitPoint = (point) => async (dispatch) => {
    try {
        const response = await fetch('http://localhost:8080/web4_EE/rest-server/points/add', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(point),
            credentials: 'include'
        });

        if (!response.ok) {
            throw new Error('Failed to submit point');
        }
        const data = await response.json();
        dispatch(addPoint(data));
        return data;
    } catch (error) {
        console.error('Ошибка сети:', error);
           }
};

const pointsSlice = createSlice({
    name: 'points',
    initialState: {
        points: [], // Хранилище точек
        r: 0, // Радиус
        status: 'idle',
        error: null,
    },
    reducers: {
        setRadius: (state, action) => {
            console.log('setRadius payload:', action.payload);

            state.r.add(action.payload);
        },
    },
    extraReducers: (builder) => {
        builder
            .addCase(fetchPoints.fulfilled, (state, action) => {
                state.points = action.payload;
                state.points.unshift(action.payload);
            })
            .addCase(submitPoint.fulfilled, (state, action) => {
                state.points.push(action.payload);
            });
    },
});

export const { setRadius, updatePoints } = pointsSlice.actions;
export default pointsSlice.reducer;
