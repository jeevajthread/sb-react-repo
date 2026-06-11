import React from 'react';

import './App.css';
import ListStudent from './components/ListStudent';
import {BrowserRouter as Router,Route,Routes} from 'react-router-dom'

import Welcome from './components/Welcome';
import CreateStudent from './components/CreateStudent';
import UpdateStudent from './components/UpdateStudent';


function App() {
  return (
    <div className="App">
     
      <Router>
        <Routes>
    <Route path="/" element={<Welcome/>}> </Route>
    <Route path="/list" element ={<ListStudent/>}></Route>
    <Route path="/add" element ={<CreateStudent/>}></Route>

    <Route path="/update/:id" element ={<UpdateStudent/>}></Route>
    
    
    </Routes>
    </Router>
       
    </div>
  );
}

export default App;
